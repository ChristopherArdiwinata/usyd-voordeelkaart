package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import v4.SolidColor;
import v4.j1;
import v4.r1;

/* JADX INFO: compiled from: AutofillHighlight.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\t\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Lv4/j1;", "brush", "Lv4/r1;", "color", "defaultColor", "e", "(Lv4/j1;JJ)Lv4/j1;", "Lz3/l3;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "LocalAutofillHighlightBrush", "b", "d", "getLocalAutofillHighlightColor$annotations", "()V", "LocalAutofillHighlightColor", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<j1> f11800a = C3881n0.h(null, new z30.a() { // from class: c3.l
        @Override // z30.a
        public final Object invoke() {
            return m.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<r1> f11801b = C3881n0.h(null, a.f11802a, 1, null);

    /* JADX INFO: compiled from: AutofillHighlight.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<r1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11802a = new a();

        a() {
        }

        public final long a() {
            return n.a();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ r1 invoke() {
            return r1.j(a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j1 b() {
        return new SolidColor(n.a(), null);
    }

    public static final AbstractC3870l3<j1> c() {
        return f11800a;
    }

    public static final AbstractC3870l3<r1> d() {
        return f11801b;
    }

    public static final j1 e(j1 j1Var, long j11, long j12) {
        return !r1.p(j11, j12) ? new SolidColor(j11, null) : j1Var;
    }
}
