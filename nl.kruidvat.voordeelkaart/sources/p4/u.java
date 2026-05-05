package p4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutofillType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b'\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Lp4/u;", "", "<init>", "(Ljava/lang/String;I)V", "EmailAddress", "Username", "Password", "NewUsername", "NewPassword", "PostalAddress", "PostalCode", "CreditCardNumber", "CreditCardSecurityCode", "CreditCardExpirationDate", "CreditCardExpirationMonth", "CreditCardExpirationYear", "CreditCardExpirationDay", "AddressCountry", "AddressRegion", "AddressLocality", "AddressStreet", "AddressAuxiliaryDetails", "PostalCodeExtended", "PersonFullName", "PersonFirstName", "PersonLastName", "PersonMiddleName", "PersonMiddleInitial", "PersonNamePrefix", "PersonNameSuffix", "PhoneNumber", "PhoneNumberDevice", "PhoneCountryCode", "PhoneNumberNational", "Gender", "BirthDateFull", "BirthDateDay", "BirthDateMonth", "BirthDateYear", "SmsOtpCode", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class u {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u EmailAddress = new u("EmailAddress", 0);
    public static final u Username = new u("Username", 1);
    public static final u Password = new u("Password", 2);
    public static final u NewUsername = new u("NewUsername", 3);
    public static final u NewPassword = new u("NewPassword", 4);
    public static final u PostalAddress = new u("PostalAddress", 5);
    public static final u PostalCode = new u("PostalCode", 6);
    public static final u CreditCardNumber = new u("CreditCardNumber", 7);
    public static final u CreditCardSecurityCode = new u("CreditCardSecurityCode", 8);
    public static final u CreditCardExpirationDate = new u("CreditCardExpirationDate", 9);
    public static final u CreditCardExpirationMonth = new u("CreditCardExpirationMonth", 10);
    public static final u CreditCardExpirationYear = new u("CreditCardExpirationYear", 11);
    public static final u CreditCardExpirationDay = new u("CreditCardExpirationDay", 12);
    public static final u AddressCountry = new u("AddressCountry", 13);
    public static final u AddressRegion = new u("AddressRegion", 14);
    public static final u AddressLocality = new u("AddressLocality", 15);
    public static final u AddressStreet = new u("AddressStreet", 16);
    public static final u AddressAuxiliaryDetails = new u("AddressAuxiliaryDetails", 17);
    public static final u PostalCodeExtended = new u("PostalCodeExtended", 18);
    public static final u PersonFullName = new u("PersonFullName", 19);
    public static final u PersonFirstName = new u("PersonFirstName", 20);
    public static final u PersonLastName = new u("PersonLastName", 21);
    public static final u PersonMiddleName = new u("PersonMiddleName", 22);
    public static final u PersonMiddleInitial = new u("PersonMiddleInitial", 23);
    public static final u PersonNamePrefix = new u("PersonNamePrefix", 24);
    public static final u PersonNameSuffix = new u("PersonNameSuffix", 25);
    public static final u PhoneNumber = new u("PhoneNumber", 26);
    public static final u PhoneNumberDevice = new u("PhoneNumberDevice", 27);
    public static final u PhoneCountryCode = new u("PhoneCountryCode", 28);
    public static final u PhoneNumberNational = new u("PhoneNumberNational", 29);
    public static final u Gender = new u("Gender", 30);
    public static final u BirthDateFull = new u("BirthDateFull", 31);
    public static final u BirthDateDay = new u("BirthDateDay", 32);
    public static final u BirthDateMonth = new u("BirthDateMonth", 33);
    public static final u BirthDateYear = new u("BirthDateYear", 34);
    public static final u SmsOtpCode = new u("SmsOtpCode", 35);

    static {
        u[] uVarArrA = a();
        $VALUES = uVarArrA;
        $ENTRIES = r30.b.a(uVarArrA);
    }

    private u(String str, int i11) {
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{EmailAddress, Username, Password, NewUsername, NewPassword, PostalAddress, PostalCode, CreditCardNumber, CreditCardSecurityCode, CreditCardExpirationDate, CreditCardExpirationMonth, CreditCardExpirationYear, CreditCardExpirationDay, AddressCountry, AddressRegion, AddressLocality, AddressStreet, AddressAuxiliaryDetails, PostalCodeExtended, PersonFullName, PersonFirstName, PersonLastName, PersonMiddleName, PersonMiddleInitial, PersonNamePrefix, PersonNameSuffix, PhoneNumber, PhoneNumberDevice, PhoneCountryCode, PhoneNumberNational, Gender, BirthDateFull, BirthDateDay, BirthDateMonth, BirthDateYear, SmsOtpCode};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
