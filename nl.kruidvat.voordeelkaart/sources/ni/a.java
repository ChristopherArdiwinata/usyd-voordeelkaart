package ni;

import com.adyen.threeds2.R;
import fh.d;
import fh.e;
import fh.g;
import gi.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.t;
import zf.a;

/* JADX INFO: compiled from: MealVoucherFRValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lni/a;", "", "<init>", "()V", "", "number", "Lof/l;", "b", "(Ljava/lang/String;)Lof/l;", "pin", "c", "expiryDate", "a", "meal-voucher-fr_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52746a = new a();

    /* JADX INFO: renamed from: ni.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MealVoucherFRValidationUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C0815a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f52748b;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f52747a = iArr;
            int[] iArr2 = new int[g.values().length];
            try {
                iArr2[g.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[g.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f52748b = iArr2;
        }
    }

    private a() {
    }

    public final FieldState<String> a(String expiryDate) {
        s.i(expiryDate, "expiryDate");
        zf.a aVarD = zf.b.f93366a.d(expiryDate);
        if (aVarD instanceof a.b) {
            return new FieldState<>(expiryDate, t.b.f58004a);
        }
        if (aVarD instanceof a.InterfaceC1354a) {
            return aVarD instanceof a.InterfaceC1354a.b ? new FieldState<>(expiryDate, new t.Invalid(f.f32499b, false, 2, null)) : aVarD instanceof a.InterfaceC1354a.c ? new FieldState<>(expiryDate, new t.Invalid(f.f32500c, false, 2, null)) : aVarD instanceof a.InterfaceC1354a.C1355a ? new FieldState<>(expiryDate, new t.Invalid(f.f32498a, false, 2, null)) : new FieldState<>(expiryDate, new t.Invalid(f.f32498a, false, 2, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final FieldState<String> b(String number) {
        s.i(number, "number");
        int i11 = C0815a.f52747a[d.f30450a.c(number).ordinal()];
        if (i11 == 1) {
            return new FieldState<>(number, t.b.f58004a);
        }
        if (i11 == 2) {
            return new FieldState<>(number, new t.Invalid(f.f32501d, false, 2, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final FieldState<String> c(String pin) {
        s.i(pin, "pin");
        int i11 = C0815a.f52748b[fh.f.f30451a.a(pin).ordinal()];
        if (i11 == 1) {
            return new FieldState<>(pin, t.b.f58004a);
        }
        if (i11 == 2) {
            return new FieldState<>(pin, new t.Invalid(f.f32502e, false, 2, null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
