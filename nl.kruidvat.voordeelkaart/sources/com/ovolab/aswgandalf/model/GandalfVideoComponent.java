package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfVideoComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfVideoComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "video", "Lcom/ovolab/aswgandalf/model/GandalfVideo;", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfVideo;)V", "getVideo", "()Lcom/ovolab/aswgandalf/model/GandalfVideo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfVideoComponent extends GandalfComponent {

    @SerializedName("video")
    private final GandalfVideo video;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfVideoComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GandalfVideoComponent copy$default(GandalfVideoComponent gandalfVideoComponent, GandalfVideo gandalfVideo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfVideo = gandalfVideoComponent.video;
        }
        return gandalfVideoComponent.copy(gandalfVideo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfVideo getVideo() {
        return this.video;
    }

    public final GandalfVideoComponent copy(GandalfVideo video) {
        return new GandalfVideoComponent(video);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfVideoComponent) && s.e(this.video, ((GandalfVideoComponent) other).video);
    }

    public final GandalfVideo getVideo() {
        return this.video;
    }

    public int hashCode() {
        GandalfVideo gandalfVideo = this.video;
        if (gandalfVideo == null) {
            return 0;
        }
        return gandalfVideo.hashCode();
    }

    public String toString() {
        return "GandalfVideoComponent(video=" + this.video + ')';
    }

    public GandalfVideoComponent(GandalfVideo gandalfVideo) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.video = gandalfVideo;
    }

    public /* synthetic */ GandalfVideoComponent(GandalfVideo gandalfVideo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfVideo);
    }
}
