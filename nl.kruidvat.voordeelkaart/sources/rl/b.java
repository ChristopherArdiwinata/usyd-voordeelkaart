package rl;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import of.AddressInputModel;
import of.FieldState;
import of.t;
import pl.AddressListItem;
import pl.AddressOutputData;

/* JADX INFO: compiled from: AddressValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lrl/b;", "", "<init>", "()V", "Lof/a;", "addressInputModel", "", "isOptional", "", "Lpl/b;", "countryOptions", "stateOptions", "Lpl/f;", "e", "(Lof/a;ZLjava/util/List;Ljava/util/List;)Lpl/f;", "d", "", "input", "shouldValidate", "Lof/l;", "b", "(Ljava/lang/String;Z)Lof/l;", "Lol/b;", "addressFormUIState", "c", "(Lof/a;Lol/b;Ljava/util/List;Ljava/util/List;Z)Lpl/f;", "a", "(Lof/a;)Lpl/f;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f65950a = new b();

    /* JADX INFO: compiled from: AddressValidationUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65951a;

        static {
            int[] iArr = new int[ol.b.values().length];
            try {
                iArr[ol.b.FULL_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ol.b.LOOKUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ol.b.POSTAL_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f65951a = iArr;
        }
    }

    private b() {
    }

    private final FieldState<String> b(String input, boolean shouldValidate) {
        return (input.length() <= 0 && shouldValidate) ? new FieldState<>(input, new t.Invalid(kl.h.f44847a, false, 2, null)) : new FieldState<>(input, t.b.f58004a);
    }

    private final AddressOutputData d(AddressInputModel addressInputModel, boolean isOptional, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        ol.d dVarA = ol.d.INSTANCE.a(addressInputModel.getCountry());
        b bVar = f65950a;
        boolean z11 = false;
        FieldState<String> fieldStateB = bVar.b(addressInputModel.getPostalCode(), dVarA.getPostalCode().getIsRequired() && !isOptional);
        FieldState<String> fieldStateB2 = bVar.b(addressInputModel.getStreet(), dVarA.getStreet().getIsRequired() && !isOptional);
        FieldState<String> fieldStateB3 = bVar.b(addressInputModel.getStateOrProvince(), dVarA.getStateProvince().getIsRequired() && !isOptional);
        FieldState<String> fieldStateB4 = bVar.b(addressInputModel.getHouseNumberOrName(), dVarA.getHouseNumber().getIsRequired() && !isOptional);
        FieldState<String> fieldStateB5 = bVar.b(addressInputModel.getApartmentSuite(), dVarA.getApartmentSuite().getIsRequired() && !isOptional);
        FieldState<String> fieldStateB6 = bVar.b(addressInputModel.getCity(), dVarA.getCity().getIsRequired() && !isOptional);
        String country = addressInputModel.getCountry();
        if (dVarA.getCountry().getIsRequired() && !isOptional) {
            z11 = true;
        }
        return new AddressOutputData(fieldStateB, fieldStateB2, fieldStateB3, fieldStateB4, fieldStateB5, fieldStateB6, bVar.b(country, z11), isOptional, countryOptions, stateOptions, addressInputModel.getCountryDisplayName());
    }

    private final AddressOutputData e(AddressInputModel addressInputModel, boolean isOptional, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        FieldState<String> fieldStateB = f65950a.b(addressInputModel.getPostalCode(), !isOptional);
        String street = addressInputModel.getStreet();
        t.b bVar = t.b.f58004a;
        return new AddressOutputData(fieldStateB, new FieldState(street, bVar), new FieldState(addressInputModel.getStateOrProvince(), bVar), new FieldState(addressInputModel.getHouseNumberOrName(), bVar), new FieldState(addressInputModel.getApartmentSuite(), bVar), new FieldState(addressInputModel.getCity(), bVar), new FieldState(addressInputModel.getCountry(), bVar), isOptional, countryOptions, stateOptions, addressInputModel.getCountryDisplayName());
    }

    public final AddressOutputData a(AddressInputModel addressInputModel) {
        s.i(addressInputModel, "addressInputModel");
        String postalCode = addressInputModel.getPostalCode();
        t.b bVar = t.b.f58004a;
        return new AddressOutputData(new FieldState(postalCode, bVar), new FieldState(addressInputModel.getStreet(), bVar), new FieldState(addressInputModel.getStateOrProvince(), bVar), new FieldState(addressInputModel.getHouseNumberOrName(), bVar), new FieldState(addressInputModel.getApartmentSuite(), bVar), new FieldState(addressInputModel.getCity(), bVar), new FieldState(addressInputModel.getCountry(), bVar), true, u.n(), u.n(), addressInputModel.getCountryDisplayName());
    }

    public final AddressOutputData c(AddressInputModel addressInputModel, ol.b addressFormUIState, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions, boolean isOptional) {
        s.i(addressInputModel, "addressInputModel");
        s.i(addressFormUIState, "addressFormUIState");
        s.i(countryOptions, "countryOptions");
        s.i(stateOptions, "stateOptions");
        int i11 = a.f65951a[addressFormUIState.ordinal()];
        return (i11 == 1 || i11 == 2) ? d(addressInputModel, isOptional, countryOptions, stateOptions) : i11 != 3 ? a(addressInputModel) : e(addressInputModel, isOptional, countryOptions, stateOptions);
    }
}
