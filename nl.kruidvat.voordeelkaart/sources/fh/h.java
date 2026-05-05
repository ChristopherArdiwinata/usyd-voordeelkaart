package fh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.t;

/* JADX INFO: compiled from: GiftCardValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lfh/h;", "", "<init>", "()V", "", "number", "Lof/l;", "b", "(Ljava/lang/String;)Lof/l;", "pin", "c", "expiryDate", "a", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f30452a = new h();

    /* JADX INFO: compiled from: GiftCardValidationUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30454b;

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
            f30453a = iArr;
            int[] iArr2 = new int[g.values().length];
            try {
                iArr2[g.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[g.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f30454b = iArr2;
        }
    }

    private h() {
    }

    public final FieldState<String> a(String expiryDate) {
        s.i(expiryDate, "expiryDate");
        return new FieldState<>(expiryDate, t.b.f58004a);
    }

    public final FieldState<String> b(String number) {
        s.i(number, "number");
        int i11 = a.f30453a[d.f30450a.c(number).ordinal()];
        if (i11 == 1) {
            return new FieldState<>(number, t.b.f58004a);
        }
        if (i11 == 2) {
            return new FieldState<>(number, new t.Invalid(xg.i.f87410a, false, 2, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final FieldState<String> c(String pin) {
        s.i(pin, "pin");
        int i11 = a.f30454b[f.f30451a.a(pin).ordinal()];
        if (i11 == 1) {
            return new FieldState<>(pin, t.b.f58004a);
        }
        if (i11 == 2) {
            return new FieldState<>(pin, new t.Invalid(xg.i.f87411b, false, 2, null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
