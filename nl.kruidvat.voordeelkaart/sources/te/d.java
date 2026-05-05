package te;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import ne.m;
import of.FieldState;
import of.t;

/* JADX INFO: compiled from: CardValidationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lte/d;", "", "<init>", "()V", "", "cardNumber", "Lwe/e;", "validation", "Lof/l;", "a", "(Ljava/lang/String;Lwe/e;)Lof/l;", "expiryDate", "Lwe/c;", "validationResult", "b", "(Ljava/lang/String;Lwe/c;)Lof/l;", "securityCode", "Lwe/g;", "c", "(Ljava/lang/String;Lwe/g;)Lof/l;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: CardValidationMapper.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f73576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f73577c;

        static {
            int[] iArr = new int[we.e.values().length];
            try {
                iArr[we.e.INVALID_ILLEGAL_CHARACTERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[we.e.INVALID_TOO_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[we.e.INVALID_TOO_LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[we.e.INVALID_UNSUPPORTED_BRAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[we.e.INVALID_LUHN_CHECK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[we.e.INVALID_OTHER_REASON.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[we.e.VALID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f73575a = iArr;
            int[] iArr2 = new int[we.c.values().length];
            try {
                iArr2[we.c.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[we.c.VALID_NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[we.c.INVALID_TOO_FAR_IN_THE_FUTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[we.c.INVALID_TOO_OLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[we.c.INVALID_OTHER_REASON.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            f73576b = iArr2;
            int[] iArr3 = new int[we.g.values().length];
            try {
                iArr3[we.g.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[we.g.VALID_HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[we.g.VALID_OPTIONAL_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[we.g.INVALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            f73577c = iArr3;
        }
    }

    public final FieldState<String> a(String cardNumber, we.e validation) {
        t invalid;
        s.i(cardNumber, "cardNumber");
        s.i(validation, "validation");
        switch (a.f73575a[validation.ordinal()]) {
            case 1:
                invalid = new t.Invalid(m.f52580j, false, 2, null);
                break;
            case 2:
                invalid = new t.Invalid(m.f52580j, false, 2, null);
                break;
            case 3:
                invalid = new t.Invalid(m.f52580j, false, 2, null);
                break;
            case 4:
                invalid = new t.Invalid(m.f52572b, true);
                break;
            case 5:
                invalid = new t.Invalid(m.f52580j, false, 2, null);
                break;
            case 6:
                invalid = new t.Invalid(m.f52580j, false, 2, null);
                break;
            case 7:
                invalid = t.b.f58004a;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new FieldState<>(cardNumber, invalid);
    }

    public final FieldState<String> b(String expiryDate, we.c validationResult) {
        t invalid;
        s.i(expiryDate, "expiryDate");
        s.i(validationResult, "validationResult");
        int i11 = a.f73576b[validationResult.ordinal()];
        if (i11 == 1 || i11 == 2) {
            invalid = t.b.f58004a;
        } else if (i11 == 3) {
            invalid = new t.Invalid(m.f52586p, false, 2, null);
        } else if (i11 == 4) {
            invalid = new t.Invalid(m.f52587q, false, 2, null);
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            invalid = new t.Invalid(m.f52585o, false, 2, null);
        }
        return new FieldState<>(expiryDate, invalid);
    }

    public final FieldState<String> c(String securityCode, we.g validationResult) {
        t invalid;
        s.i(securityCode, "securityCode");
        s.i(validationResult, "validationResult");
        String strB = xf.g.b(securityCode, new char[0]);
        int i11 = a.f73577c[validationResult.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            invalid = t.b.f58004a;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            invalid = new t.Invalid(m.f52593w, false, 2, null);
        }
        return new FieldState<>(strB, invalid);
    }
}
