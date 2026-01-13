package com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.watayouxiang.androidutils.page.TioActivity;

import java.util.ArrayList;
import java.util.List;

public class SessionContainer {

    @NonNull
    public final View rootView;
    @NonNull
    public final String chatLinkId;

    public SessionContainer( View rootView, @NonNull String chatLinkId) {
        this.rootView = rootView;

        this.chatLinkId = chatLinkId;
    }
}
