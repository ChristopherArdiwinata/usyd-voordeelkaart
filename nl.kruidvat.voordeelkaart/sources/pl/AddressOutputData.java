package pl;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import x60.r;

/* JADX INFO: renamed from: pl.f, reason: from toString */
/* JADX INFO: compiled from: AddressOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b!\u0010 R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b#\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b'\u0010-R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b(\u0010-R\u0017\u0010\u0011\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b/\u0010\u0015R\u0014\u00101\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010+¨\u00062"}, d2 = {"Lpl/f;", "Lof/o;", "Lof/l;", "", "postalCode", "street", "stateOrProvince", "houseNumberOrName", "apartmentSuite", "city", "country", "", "isOptional", "", "Lpl/b;", "countryOptions", "stateOptions", "countryDisplayName", "<init>", "(Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;ZLjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lof/l;", "g", "()Lof/l;", "b", "j", "c", "i", "d", "f", "e", "h", "Z", "k", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/String;", "getCountryDisplayName", "l", "isValid", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> postalCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> street;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> stateOrProvince;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> houseNumberOrName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> apartmentSuite;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> city;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> country;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOptional;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<AddressListItem> countryOptions;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<AddressListItem> stateOptions;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String countryDisplayName;

    public AddressOutputData(FieldState<String> postalCode, FieldState<String> street, FieldState<String> stateOrProvince, FieldState<String> houseNumberOrName, FieldState<String> apartmentSuite, FieldState<String> city, FieldState<String> country, boolean z11, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions, String countryDisplayName) {
        s.i(postalCode, "postalCode");
        s.i(street, "street");
        s.i(stateOrProvince, "stateOrProvince");
        s.i(houseNumberOrName, "houseNumberOrName");
        s.i(apartmentSuite, "apartmentSuite");
        s.i(city, "city");
        s.i(country, "country");
        s.i(countryOptions, "countryOptions");
        s.i(stateOptions, "stateOptions");
        s.i(countryDisplayName, "countryDisplayName");
        this.postalCode = postalCode;
        this.street = street;
        this.stateOrProvince = stateOrProvince;
        this.houseNumberOrName = houseNumberOrName;
        this.apartmentSuite = apartmentSuite;
        this.city = city;
        this.country = country;
        this.isOptional = z11;
        this.countryOptions = countryOptions;
        this.stateOptions = stateOptions;
        this.countryDisplayName = countryDisplayName;
    }

    public final String a() {
        CharSequence[] charSequenceArr = {this.street.b(), this.houseNumberOrName.b(), this.apartmentSuite.b()};
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 3; i11++) {
            CharSequence charSequence = charSequenceArr[i11];
            if (!r.q0(charSequence)) {
                arrayList.add(charSequence);
            }
        }
        String strC0 = u.C0(arrayList, " ", null, null, 0, null, null, 62, null);
        CharSequence[] charSequenceArr2 = {this.postalCode.b(), this.city.b(), this.stateOrProvince.b(), this.countryDisplayName};
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < 4; i12++) {
            CharSequence charSequence2 = charSequenceArr2[i12];
            if (!r.q0(charSequence2)) {
                arrayList2.add(charSequence2);
            }
        }
        String[] strArr = {strC0, u.C0(arrayList2, ", ", null, null, 0, null, null, 62, null)};
        ArrayList arrayList3 = new ArrayList();
        for (int i13 = 0; i13 < 2; i13++) {
            String str = strArr[i13];
            if (!r.q0(str)) {
                arrayList3.add(str);
            }
        }
        return u.C0(arrayList3, "\n", null, null, 0, null, null, 62, null);
    }

    public final FieldState<String> b() {
        return this.apartmentSuite;
    }

    public final FieldState<String> c() {
        return this.city;
    }

    public final FieldState<String> d() {
        return this.country;
    }

    public final List<AddressListItem> e() {
        return this.countryOptions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressOutputData)) {
            return false;
        }
        AddressOutputData addressOutputData = (AddressOutputData) other;
        return s.e(this.postalCode, addressOutputData.postalCode) && s.e(this.street, addressOutputData.street) && s.e(this.stateOrProvince, addressOutputData.stateOrProvince) && s.e(this.houseNumberOrName, addressOutputData.houseNumberOrName) && s.e(this.apartmentSuite, addressOutputData.apartmentSuite) && s.e(this.city, addressOutputData.city) && s.e(this.country, addressOutputData.country) && this.isOptional == addressOutputData.isOptional && s.e(this.countryOptions, addressOutputData.countryOptions) && s.e(this.stateOptions, addressOutputData.stateOptions) && s.e(this.countryDisplayName, addressOutputData.countryDisplayName);
    }

    public final FieldState<String> f() {
        return this.houseNumberOrName;
    }

    public final FieldState<String> g() {
        return this.postalCode;
    }

    public final List<AddressListItem> h() {
        return this.stateOptions;
    }

    public int hashCode() {
        return (((((((((((((((((((this.postalCode.hashCode() * 31) + this.street.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.houseNumberOrName.hashCode()) * 31) + this.apartmentSuite.hashCode()) * 31) + this.city.hashCode()) * 31) + this.country.hashCode()) * 31) + Boolean.hashCode(this.isOptional)) * 31) + this.countryOptions.hashCode()) * 31) + this.stateOptions.hashCode()) * 31) + this.countryDisplayName.hashCode();
    }

    public final FieldState<String> i() {
        return this.stateOrProvince;
    }

    public final FieldState<String> j() {
        return this.street;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    public boolean l() {
        return this.postalCode.getValidation().a() && this.street.getValidation().a() && this.stateOrProvince.getValidation().a() && this.houseNumberOrName.getValidation().a() && this.apartmentSuite.getValidation().a() && this.city.getValidation().a() && this.country.getValidation().a();
    }

    public String toString() {
        return "AddressOutputData(postalCode=" + this.postalCode + ", street=" + this.street + ", stateOrProvince=" + this.stateOrProvince + ", houseNumberOrName=" + this.houseNumberOrName + ", apartmentSuite=" + this.apartmentSuite + ", city=" + this.city + ", country=" + this.country + ", isOptional=" + this.isOptional + ", countryOptions=" + this.countryOptions + ", stateOptions=" + this.stateOptions + ", countryDisplayName=" + this.countryDisplayName + ")";
    }
}
