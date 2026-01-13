package com.watayouxiang.androidutils.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.FileUtils;
import android.provider.MediaStore;

import com.blankj.utilcode.util.CloseUtils;
import com.watayouxiang.androidutils.tools.TioLogger;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.FileNameMap;
import java.net.URLConnection;

public class ImageUtils {

    /**
     * 同步 图片/视频 到系统相册
     */
    public static void sync2SystemAlbum(Context context, File file) {
        String mimeType = getMimeType(file);
        Uri mediaUri = null;
        if (mimeType.contains("video")) {
            mediaUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else if (mimeType.contains("image")) {
            mediaUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        if (mediaUri == null) {
            TioLogger.e("不支持的类型");
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            String fileName = file.getName();
            ContentValues values = new ContentValues();
            values.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
            values.put(MediaStore.MediaColumns.MIME_TYPE, mimeType);
            values.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DCIM);
            ContentResolver resolver = context.getContentResolver();
            Uri uri = resolver.insert(mediaUri, values);

            OutputStream out = null;
            FileInputStream fis = null;
            try {
                out = resolver.openOutputStream(uri);
                fis = new FileInputStream(file);
                FileUtils.copy(fis, out);

                TioLogger.d("同步到系统相册成功: " + uri.getPath());
            } catch (Exception e) {
                TioLogger.e("同步到系统相册失败：" + e.getMessage());
            } finally {
                CloseUtils.closeIO(out);
                CloseUtils.closeIO(fis);
            }
        } else {
            MediaScannerConnection.scanFile(context, new String[]{file.getPath()}, new String[]{mimeType}, (path, uri) -> TioLogger.d("同步到系统相册成功: " + path));
        }
    }

    public static String getMimeType(File file) {
        FileNameMap fileNameMap = URLConnection.getFileNameMap();
        String type = fileNameMap.getContentTypeFor(file.getName());
        return type;
    }
}
