package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import oz.GandalfUIVideo;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfVideoUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lqz/w0;", "Lpz/a;", "Loz/f;", "video", "Lpz/b;", "properties", "<init>", "(Loz/f;Lpz/b;)V", "c", "Loz/f;", "getVideo", "()Loz/f;", "d", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIVideo video;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(GandalfUIVideo video, GandalfUIComponentProperties properties) {
        super(properties);
        kotlin.jvm.internal.s.i(video, "video");
        kotlin.jvm.internal.s.i(properties, "properties");
        this.video = video;
    }
}
