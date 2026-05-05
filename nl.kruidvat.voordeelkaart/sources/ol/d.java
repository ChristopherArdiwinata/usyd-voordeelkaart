package ol;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AddressSpecification.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0016\u0010BA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0014\u0010\u000ej\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lol/d;", "", "Lol/d$a;", "street", "houseNumber", "apartmentSuite", "postalCode", "city", "stateProvince", "country", "<init>", "(Ljava/lang/String;ILol/d$a;Lol/d$a;Lol/d$a;Lol/d$a;Lol/d$a;Lol/d$a;Lol/d$a;)V", "Lol/d$a;", "l", "()Lol/d$a;", "i", "b", "j", "c", "k", "d", "Companion", "a", "BR", "CA", "GB", "US", "DEFAULT", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d BR;
    public static final d CA;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final d DEFAULT;
    public static final d GB;
    public static final d US;
    private final AddressFieldSpec apartmentSuite;
    private final AddressFieldSpec city;
    private final AddressFieldSpec country;
    private final AddressFieldSpec houseNumber;
    private final AddressFieldSpec postalCode;
    private final AddressFieldSpec stateProvince;
    private final AddressFieldSpec street;

    /* JADX INFO: renamed from: ol.d$a, reason: from toString */
    /* JADX INFO: compiled from: AddressSpecification.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lol/d$a;", "", "", "isRequired", "", "styleResId", "optionalStyleResId", "<init>", "(ZILjava/lang/Integer;)V", "isOptional", "b", "(Z)Ljava/lang/Integer;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "I", "Ljava/lang/Integer;", "getOptionalStyleResId", "()Ljava/lang/Integer;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AddressFieldSpec {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isRequired;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int styleResId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer optionalStyleResId;

        public AddressFieldSpec(boolean z11, int i11, Integer num) {
            this.isRequired = z11;
            this.styleResId = i11;
            this.optionalStyleResId = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getStyleResId() {
            return this.styleResId;
        }

        public final Integer b(boolean isOptional) {
            return isOptional ? this.optionalStyleResId : Integer.valueOf(this.styleResId);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddressFieldSpec)) {
                return false;
            }
            AddressFieldSpec addressFieldSpec = (AddressFieldSpec) other;
            return this.isRequired == addressFieldSpec.isRequired && this.styleResId == addressFieldSpec.styleResId && kotlin.jvm.internal.s.e(this.optionalStyleResId, addressFieldSpec.optionalStyleResId);
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.isRequired) * 31) + Integer.hashCode(this.styleResId)) * 31;
            Integer num = this.optionalStyleResId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "AddressFieldSpec(isRequired=" + this.isRequired + ", styleResId=" + this.styleResId + ", optionalStyleResId=" + this.optionalStyleResId + ")";
        }
    }

    /* JADX INFO: renamed from: ol.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddressSpecification.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lol/d$b;", "", "<init>", "()V", "", "countryCode", "Lol/d;", "a", "(Ljava/lang/String;)Lol/d;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(String countryCode) {
            d next;
            Iterator<d> it = d.h().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(next.name(), countryCode)) {
                    break;
                }
            }
            d dVar = next;
            return dVar == null ? d.DEFAULT : dVar;
        }

        private Companion() {
        }
    }

    static {
        int i11 = kl.i.D;
        int i12 = kl.i.E;
        AddressFieldSpec addressFieldSpec = new AddressFieldSpec(true, i11, Integer.valueOf(i12));
        int i13 = kl.i.f44877t;
        int i14 = kl.i.f44878u;
        AddressFieldSpec addressFieldSpec2 = new AddressFieldSpec(true, i13, Integer.valueOf(i14));
        int i15 = kl.i.f44867j;
        int i16 = kl.i.f44868k;
        AddressFieldSpec addressFieldSpec3 = new AddressFieldSpec(false, i15, Integer.valueOf(i16));
        int i17 = kl.i.f44882y;
        int i18 = kl.i.f44883z;
        AddressFieldSpec addressFieldSpec4 = new AddressFieldSpec(true, i17, Integer.valueOf(i18));
        int i19 = kl.i.f44870m;
        int i21 = kl.i.f44871n;
        AddressFieldSpec addressFieldSpec5 = new AddressFieldSpec(true, i19, Integer.valueOf(i21));
        int i22 = kl.i.f44876s;
        AddressFieldSpec addressFieldSpec6 = new AddressFieldSpec(true, i22, null);
        int i23 = kl.i.f44875r;
        BR = new d("BR", 0, addressFieldSpec, addressFieldSpec2, addressFieldSpec3, addressFieldSpec4, addressFieldSpec5, addressFieldSpec6, new AddressFieldSpec(true, i23, null));
        int i24 = kl.i.f44859b;
        int i25 = kl.i.f44860c;
        AddressFieldSpec addressFieldSpec7 = new AddressFieldSpec(true, i24, Integer.valueOf(i25));
        AddressFieldSpec addressFieldSpec8 = new AddressFieldSpec(false, 0, 0);
        AddressFieldSpec addressFieldSpec9 = new AddressFieldSpec(false, i15, Integer.valueOf(i16));
        AddressFieldSpec addressFieldSpec10 = new AddressFieldSpec(true, i17, Integer.valueOf(i18));
        AddressFieldSpec addressFieldSpec11 = new AddressFieldSpec(true, i19, Integer.valueOf(i21));
        int i26 = kl.i.B;
        CA = new d("CA", 1, addressFieldSpec7, addressFieldSpec8, addressFieldSpec9, addressFieldSpec10, addressFieldSpec11, new AddressFieldSpec(true, i26, null), new AddressFieldSpec(true, i23, null));
        GB = new d("GB", 2, new AddressFieldSpec(true, i11, Integer.valueOf(i12)), new AddressFieldSpec(true, i13, Integer.valueOf(i14)), new AddressFieldSpec(false, 0, 0), new AddressFieldSpec(true, i17, Integer.valueOf(i18)), new AddressFieldSpec(true, kl.i.f44872o, Integer.valueOf(kl.i.f44873p)), new AddressFieldSpec(false, 0, 0), new AddressFieldSpec(true, i23, null));
        US = new d("US", 3, new AddressFieldSpec(true, i24, Integer.valueOf(i25)), new AddressFieldSpec(false, 0, 0), new AddressFieldSpec(false, i15, Integer.valueOf(i16)), new AddressFieldSpec(true, kl.i.F, Integer.valueOf(kl.i.G)), new AddressFieldSpec(true, i19, Integer.valueOf(i21)), new AddressFieldSpec(true, i22, null), new AddressFieldSpec(true, i23, null));
        DEFAULT = new d("DEFAULT", 4, new AddressFieldSpec(true, i11, Integer.valueOf(i12)), new AddressFieldSpec(true, i13, Integer.valueOf(i14)), new AddressFieldSpec(false, i15, Integer.valueOf(i16)), new AddressFieldSpec(true, i17, Integer.valueOf(i18)), new AddressFieldSpec(true, i19, Integer.valueOf(i21)), new AddressFieldSpec(true, i26, Integer.valueOf(kl.i.C)), new AddressFieldSpec(true, i23, null));
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = r30.b.a(dVarArrA);
        INSTANCE = new Companion(null);
    }

    private d(String str, int i11, AddressFieldSpec addressFieldSpec, AddressFieldSpec addressFieldSpec2, AddressFieldSpec addressFieldSpec3, AddressFieldSpec addressFieldSpec4, AddressFieldSpec addressFieldSpec5, AddressFieldSpec addressFieldSpec6, AddressFieldSpec addressFieldSpec7) {
        this.street = addressFieldSpec;
        this.houseNumber = addressFieldSpec2;
        this.apartmentSuite = addressFieldSpec3;
        this.postalCode = addressFieldSpec4;
        this.city = addressFieldSpec5;
        this.stateProvince = addressFieldSpec6;
        this.country = addressFieldSpec7;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{BR, CA, GB, US, DEFAULT};
    }

    public static r30.a<d> h() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AddressFieldSpec getApartmentSuite() {
        return this.apartmentSuite;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AddressFieldSpec getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final AddressFieldSpec getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final AddressFieldSpec getHouseNumber() {
        return this.houseNumber;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final AddressFieldSpec getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final AddressFieldSpec getStateProvince() {
        return this.stateProvince;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final AddressFieldSpec getStreet() {
        return this.street;
    }
}
