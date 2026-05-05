package hz;

import android.graphics.Color;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBlockSlotComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import oz.e;
import pz.a;
import v4.r1;
import v4.t1;

/* JADX INFO: compiled from: MapUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lpz/a$a;", "", "value", "Lv4/r1;", "a", "(Lpz/a$a;Ljava/lang/String;)Lv4/r1;", "Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent$Size;", "Loz/e;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent$Size;)Loz/e;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: hz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class C0502a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35753a;

        static {
            int[] iArr = new int[GandalfBlockSlotComponent.Size.values().length];
            try {
                iArr[GandalfBlockSlotComponent.Size.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GandalfBlockSlotComponent.Size.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f35753a = iArr;
        }
    }

    public static final r1 a(a.Companion companion, String str) {
        s.i(companion, "<this>");
        if (str == null) {
            return null;
        }
        try {
            return r1.j(t1.b(Color.parseColor(str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final e b(GandalfBlockSlotComponent.Size size) {
        s.i(size, "<this>");
        int i11 = C0502a.f35753a[size.ordinal()];
        if (i11 == 1) {
            return e.SHORT;
        }
        if (i11 == 2) {
            return e.LONG;
        }
        throw new NoWhenBranchMatchedException();
    }
}
