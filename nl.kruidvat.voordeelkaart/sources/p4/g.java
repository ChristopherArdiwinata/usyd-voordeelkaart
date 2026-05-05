package p4;

import com.adyen.threeds2.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: AndroidAutofillType.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\"6\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007\"\u001e\u0010\f\u001a\u00020\u0002*\u00020\u00018@X\u0080\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\t¨\u0006\r"}, d2 = {"Ljava/util/HashMap;", "Lp4/u;", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getAndroidAutofillTypes$annotations", "()V", "androidAutofillTypes", "(Lp4/u;)Ljava/lang/String;", "getAndroidType$annotations", "(Lp4/u;)V", "androidType", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<u, String> f60846a = r0.k(l30.z.a(u.EmailAddress, "emailAddress"), l30.z.a(u.Username, "username"), l30.z.a(u.Password, "password"), l30.z.a(u.NewUsername, "newUsername"), l30.z.a(u.NewPassword, "newPassword"), l30.z.a(u.PostalAddress, "postalAddress"), l30.z.a(u.PostalCode, "postalCode"), l30.z.a(u.CreditCardNumber, "creditCardNumber"), l30.z.a(u.CreditCardSecurityCode, "creditCardSecurityCode"), l30.z.a(u.CreditCardExpirationDate, "creditCardExpirationDate"), l30.z.a(u.CreditCardExpirationMonth, "creditCardExpirationMonth"), l30.z.a(u.CreditCardExpirationYear, "creditCardExpirationYear"), l30.z.a(u.CreditCardExpirationDay, "creditCardExpirationDay"), l30.z.a(u.AddressCountry, "addressCountry"), l30.z.a(u.AddressRegion, "addressRegion"), l30.z.a(u.AddressLocality, "addressLocality"), l30.z.a(u.AddressStreet, "streetAddress"), l30.z.a(u.AddressAuxiliaryDetails, "extendedAddress"), l30.z.a(u.PostalCodeExtended, "extendedPostalCode"), l30.z.a(u.PersonFullName, "personName"), l30.z.a(u.PersonFirstName, "personGivenName"), l30.z.a(u.PersonLastName, "personFamilyName"), l30.z.a(u.PersonMiddleName, "personMiddleName"), l30.z.a(u.PersonMiddleInitial, "personMiddleInitial"), l30.z.a(u.PersonNamePrefix, "personNamePrefix"), l30.z.a(u.PersonNameSuffix, "personNameSuffix"), l30.z.a(u.PhoneNumber, "phoneNumber"), l30.z.a(u.PhoneNumberDevice, "phoneNumberDevice"), l30.z.a(u.PhoneCountryCode, "phoneCountryCode"), l30.z.a(u.PhoneNumberNational, "phoneNational"), l30.z.a(u.Gender, "gender"), l30.z.a(u.BirthDateFull, "birthDateFull"), l30.z.a(u.BirthDateDay, "birthDateDay"), l30.z.a(u.BirthDateMonth, "birthDateMonth"), l30.z.a(u.BirthDateYear, "birthDateYear"), l30.z.a(u.SmsOtpCode, "smsOTPCode"));

    public static final String a(u uVar) {
        String str = f60846a.get(uVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }
}
