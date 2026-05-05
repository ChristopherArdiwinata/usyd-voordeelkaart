package m1;

import android.media.MediaCodec;
import android.util.Range;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import b1.y0;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: HighSpeedFpsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lm1/e;", "", "<init>", "()V", "Landroid/util/Range;", "", "", "c", "(Landroid/util/Range;)Z", "f", "(Landroid/util/Range;)Landroid/util/Range;", "", "Landroidx/camera/core/impl/w$f;", "b", "(Ljava/util/Collection;)Z", "Landroidx/camera/core/impl/i$a;", "a", "(Landroidx/camera/core/impl/i$a;)Z", "Landroidx/camera/core/impl/DeferrableSurface;", "d", "(Landroidx/camera/core/impl/DeferrableSurface;)Z", "outputConfigs", "repeatingConfigBuilder", "Ll30/j0;", "e", "(Ljava/util/Collection;Landroidx/camera/core/impl/i$a;)V", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f48960a = new a(null);

    /* JADX INFO: compiled from: HighSpeedFpsModifier.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lm1/e$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "PREVIEW_ONLY_FPS_LOWER", "I", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final boolean a(i.a aVar) {
        Set<DeferrableSurface> setM = aVar.m();
        s.h(setM, "getSurfaces(...)");
        Set<DeferrableSurface> set = setM;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (DeferrableSurface deferrableSurface : set) {
            s.f(deferrableSurface);
            if (d(deferrableSurface)) {
                return true;
            }
        }
        return false;
    }

    private final boolean b(Collection<? extends w.f> collection) {
        Collection<? extends w.f> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            DeferrableSurface deferrableSurfaceF = ((w.f) it.next()).f();
            s.h(deferrableSurfaceF, "getSurface(...)");
            if (d(deferrableSurfaceF)) {
                return true;
            }
        }
        return false;
    }

    private final boolean c(Range<Integer> range) {
        return ((Number) range.getUpper()).intValue() >= 120 && s.e(range.getLower(), range.getUpper());
    }

    private final boolean d(DeferrableSurface deferrableSurface) {
        return s.e(deferrableSurface.g(), MediaCodec.class);
    }

    private final Range<Integer> f(Range<Integer> range) {
        Range<Integer> range2 = new Range<>(30, range.getUpper());
        y0.a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
        return range2;
    }

    public final void e(Collection<? extends w.f> outputConfigs, i.a repeatingConfigBuilder) {
        Range<Integer> rangeL;
        s.i(outputConfigs, "outputConfigs");
        s.i(repeatingConfigBuilder, "repeatingConfigBuilder");
        if (outputConfigs.size() != 2 || !b(outputConfigs) || a(repeatingConfigBuilder) || (rangeL = repeatingConfigBuilder.l()) == null) {
            return;
        }
        if (!c(rangeL)) {
            rangeL = null;
        }
        if (rangeL != null) {
            repeatingConfigBuilder.p(f(rangeL));
        }
    }
}
