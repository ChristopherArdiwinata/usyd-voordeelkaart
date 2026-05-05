package zj;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import of.t;
import pf.p;
import vj.g;
import x60.r;

/* JADX INFO: renamed from: zj.e, reason: from toString */
/* JADX INFO: compiled from: PayToOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0080\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b&\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b.\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b7\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u0010\u001dR\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b6\u0010<R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b0\u0010:\u001a\u0004\b*\u0010<R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\bA\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b4\u0010<R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\b1\u0010<R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b,\u0010:\u001a\u0004\b8\u0010<R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b>\u0010<R\u0014\u0010I\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010HR\u0014\u0010M\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010H¨\u0006N"}, d2 = {"Lzj/e;", "Lof/o;", "Lzj/d;", "mode", "Lzj/b;", "payIdTypeModel", "", "mobilePhoneNumber", "emailAddress", "abnNumber", "organizationId", "bsbStateBranch", "bsbAccountNumber", EContextPaymentMethod.FIRST_NAME, EContextPaymentMethod.LAST_NAME, "<init>", "(Lzj/d;Lzj/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "phoneNumber", "Lof/l;", "B", "(Ljava/lang/String;)Lof/l;", "y", "v", "C", "x", "w", "z", "A", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzj/d;", "n", "()Lzj/d;", "b", "Lzj/b;", "q", "()Lzj/b;", "c", "Ljava/lang/String;", "m", "d", "g", "e", "f", "o", "h", "i", "j", "k", "Lof/l;", "r", "()Lof/l;", "phoneNumberFieldState", "l", "emailAddressFieldState", "abnNumberFieldState", "p", "organizationIdFieldState", "bsbStateBranchFieldState", "bsbAccountNumberFieldState", "firstNameFieldState", "lastNameFieldState", "t", "()Z", "isPayIdValid", "s", "isBsbValid", "u", "isValid", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayToOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final d mode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final b payIdTypeModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String mobilePhoneNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String emailAddress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String abnNumber;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String organizationId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String bsbStateBranch;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String bsbAccountNumber;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastName;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> phoneNumberFieldState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> emailAddressFieldState;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> abnNumberFieldState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> organizationIdFieldState;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> bsbStateBranchFieldState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> bsbAccountNumberFieldState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> firstNameFieldState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> lastNameFieldState;

    /* JADX INFO: renamed from: zj.e$a */
    /* JADX INFO: compiled from: PayToOutputData.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f93464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f93465b;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PAY_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BSB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f93464a = iArr;
            int[] iArr2 = new int[zj.a.values().length];
            try {
                iArr2[zj.a.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[zj.a.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[zj.a.ABN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[zj.a.ORGANIZATION_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f93465b = iArr2;
        }
    }

    public PayToOutputData(d mode, b bVar, String mobilePhoneNumber, String emailAddress, String abnNumber, String organizationId, String bsbStateBranch, String bsbAccountNumber, String firstName, String lastName) {
        s.i(mode, "mode");
        s.i(mobilePhoneNumber, "mobilePhoneNumber");
        s.i(emailAddress, "emailAddress");
        s.i(abnNumber, "abnNumber");
        s.i(organizationId, "organizationId");
        s.i(bsbStateBranch, "bsbStateBranch");
        s.i(bsbAccountNumber, "bsbAccountNumber");
        s.i(firstName, "firstName");
        s.i(lastName, "lastName");
        this.mode = mode;
        this.payIdTypeModel = bVar;
        this.mobilePhoneNumber = mobilePhoneNumber;
        this.emailAddress = emailAddress;
        this.abnNumber = abnNumber;
        this.organizationId = organizationId;
        this.bsbStateBranch = bsbStateBranch;
        this.bsbAccountNumber = bsbAccountNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumberFieldState = B(mobilePhoneNumber);
        this.emailAddressFieldState = y(emailAddress);
        this.abnNumberFieldState = v(abnNumber);
        this.organizationIdFieldState = C(organizationId);
        this.bsbStateBranchFieldState = x(bsbStateBranch);
        this.bsbAccountNumberFieldState = w(bsbAccountNumber);
        this.firstNameFieldState = z(firstName);
        this.lastNameFieldState = A(lastName);
    }

    private final FieldState<String> A(String lastName) {
        return !r.q0(lastName) ? new FieldState<>(lastName, t.b.f58004a) : new FieldState<>(lastName, new t.Invalid(g.f81152d, false, 2, null));
    }

    private final FieldState<String> B(String phoneNumber) {
        return (r.q0(phoneNumber) || !bk.a.f10555a.e(phoneNumber)) ? new FieldState<>(phoneNumber, new t.Invalid(g.f81156h, false, 2, null)) : new FieldState<>(phoneNumber, t.b.f58004a);
    }

    private final FieldState<String> C(String organizationId) {
        return (r.q0(organizationId) || !bk.a.f10555a.d(organizationId)) ? new FieldState<>(organizationId, new t.Invalid(g.f81155g, false, 2, null)) : new FieldState<>(organizationId, t.b.f58004a);
    }

    private final boolean s() {
        return this.bsbStateBranchFieldState.getValidation().a() && this.bsbAccountNumberFieldState.getValidation().a();
    }

    private final boolean t() {
        b bVar = this.payIdTypeModel;
        zj.a type = bVar != null ? bVar.getType() : null;
        int i11 = type == null ? -1 : a.f93465b[type.ordinal()];
        if (i11 == -1) {
            return false;
        }
        if (i11 == 1) {
            return this.phoneNumberFieldState.getValidation().a();
        }
        if (i11 == 2) {
            return this.emailAddressFieldState.getValidation().a();
        }
        if (i11 == 3) {
            return this.abnNumberFieldState.getValidation().a();
        }
        if (i11 == 4) {
            return this.organizationIdFieldState.getValidation().a();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final FieldState<String> v(String abnNumber) {
        return (r.q0(abnNumber) || !bk.a.f10555a.a(abnNumber)) ? new FieldState<>(abnNumber, new t.Invalid(g.f81153e, false, 2, null)) : new FieldState<>(abnNumber, t.b.f58004a);
    }

    private final FieldState<String> w(String bsbAccountNumber) {
        return (r.q0(bsbAccountNumber) || !bk.a.f10555a.b(bsbAccountNumber)) ? new FieldState<>(bsbAccountNumber, new t.Invalid(g.f81149a, false, 2, null)) : new FieldState<>(bsbAccountNumber, t.b.f58004a);
    }

    private final FieldState<String> x(String bsbStateBranch) {
        return (r.q0(bsbStateBranch) || !bk.a.f10555a.c(bsbStateBranch)) ? new FieldState<>(bsbStateBranch, new t.Invalid(g.f81150b, false, 2, null)) : new FieldState<>(bsbStateBranch, t.b.f58004a);
    }

    private final FieldState<String> y(String emailAddress) {
        return (r.q0(emailAddress) || !p.f61449a.b(emailAddress)) ? new FieldState<>(emailAddress, new t.Invalid(g.f81154f, false, 2, null)) : new FieldState<>(emailAddress, t.b.f58004a);
    }

    private final FieldState<String> z(String firstName) {
        return !r.q0(firstName) ? new FieldState<>(firstName, t.b.f58004a) : new FieldState<>(firstName, new t.Invalid(g.f81151c, false, 2, null));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAbnNumber() {
        return this.abnNumber;
    }

    public final FieldState<String> b() {
        return this.abnNumberFieldState;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBsbAccountNumber() {
        return this.bsbAccountNumber;
    }

    public final FieldState<String> d() {
        return this.bsbAccountNumberFieldState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBsbStateBranch() {
        return this.bsbStateBranch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayToOutputData)) {
            return false;
        }
        PayToOutputData payToOutputData = (PayToOutputData) other;
        return this.mode == payToOutputData.mode && s.e(this.payIdTypeModel, payToOutputData.payIdTypeModel) && s.e(this.mobilePhoneNumber, payToOutputData.mobilePhoneNumber) && s.e(this.emailAddress, payToOutputData.emailAddress) && s.e(this.abnNumber, payToOutputData.abnNumber) && s.e(this.organizationId, payToOutputData.organizationId) && s.e(this.bsbStateBranch, payToOutputData.bsbStateBranch) && s.e(this.bsbAccountNumber, payToOutputData.bsbAccountNumber) && s.e(this.firstName, payToOutputData.firstName) && s.e(this.lastName, payToOutputData.lastName);
    }

    public final FieldState<String> f() {
        return this.bsbStateBranchFieldState;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final FieldState<String> h() {
        return this.emailAddressFieldState;
    }

    public int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        b bVar = this.payIdTypeModel;
        return ((((((((((((((((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.mobilePhoneNumber.hashCode()) * 31) + this.emailAddress.hashCode()) * 31) + this.abnNumber.hashCode()) * 31) + this.organizationId.hashCode()) * 31) + this.bsbStateBranch.hashCode()) * 31) + this.bsbAccountNumber.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public final FieldState<String> j() {
        return this.firstNameFieldState;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final FieldState<String> l() {
        return this.lastNameFieldState;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getMobilePhoneNumber() {
        return this.mobilePhoneNumber;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final d getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final FieldState<String> p() {
        return this.organizationIdFieldState;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final b getPayIdTypeModel() {
        return this.payIdTypeModel;
    }

    public final FieldState<String> r() {
        return this.phoneNumberFieldState;
    }

    public String toString() {
        return "PayToOutputData(mode=" + this.mode + ", payIdTypeModel=" + this.payIdTypeModel + ", mobilePhoneNumber=" + this.mobilePhoneNumber + ", emailAddress=" + this.emailAddress + ", abnNumber=" + this.abnNumber + ", organizationId=" + this.organizationId + ", bsbStateBranch=" + this.bsbStateBranch + ", bsbAccountNumber=" + this.bsbAccountNumber + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ")";
    }

    public boolean u() {
        boolean zT;
        int i11 = a.f93464a[this.mode.ordinal()];
        if (i11 == 1) {
            zT = t();
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zT = s();
        }
        return zT && this.firstNameFieldState.getValidation().a() && this.lastNameFieldState.getValidation().a();
    }
}
