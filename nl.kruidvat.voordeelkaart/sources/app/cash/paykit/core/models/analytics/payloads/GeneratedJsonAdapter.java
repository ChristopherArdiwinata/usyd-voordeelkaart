package app.cash.paykit.core.models.analytics.payloads;

import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import ob.a;
import p10.f;
import p10.i;
import p10.n;
import p10.q;
import q10.c;

/* JADX INFO: renamed from: app.cash.paykit.core.models.analytics.payloads.AnalyticsCustomerRequestPayloadJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: AnalyticsCustomerRequestPayloadJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayloadJsonAdapter;", "Lp10/f;", "Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "Lp10/q;", "moshi", "<init>", "(Lp10/q;)V", "", "toString", "()Ljava/lang/String;", "Lp10/i;", "reader", "i", "(Lp10/i;)Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "Lp10/n;", "writer", "value_", "Ll30/j0;", "j", "(Lp10/n;Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;)V", "Lp10/i$a;", "a", "Lp10/i$a;", "options", "b", "Lp10/f;", "stringAdapter", "c", "nullableStringAdapter", "Lob/a;", "d", "nullablePiiStringAdapter", "", "e", "nullableLongAdapter", "Ljava/lang/reflect/Constructor;", "f", "Ljava/lang/reflect/Constructor;", "constructorRef", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeneratedJsonAdapter extends f<AnalyticsCustomerRequestPayload> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i.a options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f<String> stringAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f<String> nullableStringAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<a> nullablePiiStringAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f<Long> nullableLongAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private volatile Constructor<AnalyticsCustomerRequestPayload> constructorRef;

    public GeneratedJsonAdapter(q moshi) {
        s.i(moshi, "moshi");
        i.a aVarA = i.a.a("mobile_cap_pk_customer_request_sdk_version", "mobile_cap_pk_customer_request_client_ua", "mobile_cap_pk_customer_request_platform", "mobile_cap_pk_customer_request_client_id", "mobile_cap_pk_customer_request_environment", "mobile_cap_pk_customer_request_action", "mobile_cap_pk_customer_request_create_actions", "mobile_cap_pk_customer_request_create_channel", "mobile_cap_pk_customer_request_create_redirect_url", "mobile_cap_pk_customer_request_create_reference_id", "mobile_cap_pk_customer_request_create_metadata", "mobile_cap_pk_customer_request_status", "mobile_cap_pk_customer_request_channel", "mobile_cap_pk_customer_request_customer_request_id", "mobile_cap_pk_customer_request_actions", "mobile_cap_pk_customer_request_auth_mobile_url", "mobile_cap_pk_customer_request_redirect_url", "mobile_cap_pk_customer_request_created_at", "mobile_cap_pk_customer_request_updated_at", "mobile_cap_pk_customer_request_origin_id", "mobile_cap_pk_customer_request_origin_type", "mobile_cap_pk_customer_request_grants", "mobile_cap_pk_customer_request_reference_id", "mobile_cap_pk_customer_request_requester_name", "mobile_cap_pk_customer_request_customer_id", "mobile_cap_pk_customer_request_customer_cashtag", "mobile_cap_pk_customer_request_metadata", "mobile_cap_pk_customer_request_update_actions", "mobile_cap_pk_customer_request_update_reference_id", "mobile_cap_pk_customer_request_update_metadata", "mobile_cap_pk_customer_request_approved_grants", "mobile_cap_pk_customer_request_error_category", "mobile_cap_pk_customer_request_error_code", "mobile_cap_pk_customer_request_error_detail", "mobile_cap_pk_customer_request_error_field");
        s.h(aVarA, "of(\"mobile_cap_pk_custom…mer_request_error_field\")");
        this.options = aVarA;
        f<String> fVarF = moshi.f(String.class, a1.d(), "sdkVersion");
        s.h(fVarF, "moshi.adapter(String::cl…et(),\n      \"sdkVersion\")");
        this.stringAdapter = fVarF;
        f<String> fVarF2 = moshi.f(String.class, a1.d(), "action");
        s.h(fVarF2, "moshi.adapter(String::cl…    emptySet(), \"action\")");
        this.nullableStringAdapter = fVarF2;
        f<a> fVarF3 = moshi.f(a.class, a1.d(), "createRedirectUrl");
        s.h(fVarF3, "moshi.adapter(PiiString:…t(), \"createRedirectUrl\")");
        this.nullablePiiStringAdapter = fVarF3;
        f<Long> fVarF4 = moshi.f(Long.class, a1.d(), "createdAt");
        s.h(fVarF4, "moshi.adapter(Long::clas… emptySet(), \"createdAt\")");
        this.nullableLongAdapter = fVarF4;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AnalyticsCustomerRequestPayload b(i reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        String str;
        int i11;
        s.i(reader, "reader");
        reader.f();
        int i12 = -1;
        String str2 = null;
        String strB = null;
        String strB2 = null;
        String strB3 = null;
        String strB4 = null;
        String strB5 = null;
        String strB6 = null;
        String strB7 = null;
        a aVarB = null;
        a aVarB2 = null;
        String strB8 = null;
        String strB9 = null;
        String strB10 = null;
        String strB11 = null;
        String strB12 = null;
        String strB13 = null;
        a aVarB3 = null;
        Long lB = null;
        Long lB2 = null;
        String strB14 = null;
        String strB15 = null;
        String strB16 = null;
        a aVarB4 = null;
        String strB17 = null;
        String strB18 = null;
        a aVarB5 = null;
        String strB19 = null;
        String strB20 = null;
        a aVarB6 = null;
        String strB21 = null;
        String strB22 = null;
        String strB23 = null;
        String strB24 = null;
        String strB25 = null;
        String strB26 = null;
        int i13 = -1;
        while (true) {
            String str3 = str2;
            String str4 = strB;
            String str5 = strB2;
            String str6 = strB3;
            String str7 = strB4;
            String str8 = strB5;
            String str9 = strB6;
            String str10 = strB7;
            a aVar = aVarB;
            if (!reader.s()) {
                a aVar2 = aVarB2;
                reader.k();
                String str11 = strB8;
                if (i12 == 31 && i13 == -8) {
                    if (str3 == null) {
                        JsonDataException jsonDataExceptionN = c.n("sdkVersion", "mobile_cap_pk_customer_request_sdk_version", reader);
                        s.h(jsonDataExceptionN, "missingProperty(\"sdkVers…est_sdk_version\", reader)");
                        throw jsonDataExceptionN;
                    }
                    if (str4 == null) {
                        JsonDataException jsonDataExceptionN2 = c.n("clientUserAgent", "mobile_cap_pk_customer_request_client_ua", reader);
                        s.h(jsonDataExceptionN2, "missingProperty(\"clientU…quest_client_ua\", reader)");
                        throw jsonDataExceptionN2;
                    }
                    if (str5 == null) {
                        JsonDataException jsonDataExceptionN3 = c.n("requestPlatform", "mobile_cap_pk_customer_request_platform", reader);
                        s.h(jsonDataExceptionN3, "missingProperty(\"request…equest_platform\", reader)");
                        throw jsonDataExceptionN3;
                    }
                    if (str6 == null) {
                        JsonDataException jsonDataExceptionN4 = c.n("clientId", "mobile_cap_pk_customer_request_client_id", reader);
                        s.h(jsonDataExceptionN4, "missingProperty(\"clientI…quest_client_id\", reader)");
                        throw jsonDataExceptionN4;
                    }
                    if (str7 != null) {
                        return new AnalyticsCustomerRequestPayload(str3, str4, str5, str6, str7, str8, str9, str10, aVar, aVar2, str11, strB9, strB10, strB11, strB12, strB13, aVarB3, lB, lB2, strB14, strB15, strB16, aVarB4, strB17, strB18, aVarB5, strB19, strB20, aVarB6, strB21, strB22, strB23, strB24, strB25, strB26);
                    }
                    JsonDataException jsonDataExceptionN5 = c.n("environment", "mobile_cap_pk_customer_request_environment", reader);
                    s.h(jsonDataExceptionN5, "missingProperty(\"environ…est_environment\", reader)");
                    throw jsonDataExceptionN5;
                }
                int i14 = i12;
                int i15 = i13;
                Constructor<AnalyticsCustomerRequestPayload> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    Class cls = Integer.TYPE;
                    str = "sdkVersion";
                    declaredConstructor = AnalyticsCustomerRequestPayload.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, a.class, a.class, String.class, String.class, String.class, String.class, String.class, String.class, a.class, Long.class, Long.class, String.class, String.class, String.class, a.class, String.class, String.class, a.class, String.class, String.class, a.class, String.class, String.class, String.class, String.class, String.class, String.class, cls, cls, c.f62320c);
                    this.constructorRef = declaredConstructor;
                    s.h(declaredConstructor, "AnalyticsCustomerRequest…his.constructorRef = it }");
                } else {
                    str = "sdkVersion";
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionN6 = c.n(str, "mobile_cap_pk_customer_request_sdk_version", reader);
                    s.h(jsonDataExceptionN6, "missingProperty(\"sdkVers…est_sdk_version\", reader)");
                    throw jsonDataExceptionN6;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionN7 = c.n("clientUserAgent", "mobile_cap_pk_customer_request_client_ua", reader);
                    s.h(jsonDataExceptionN7, "missingProperty(\"clientU…quest_client_ua\", reader)");
                    throw jsonDataExceptionN7;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionN8 = c.n("requestPlatform", "mobile_cap_pk_customer_request_platform", reader);
                    s.h(jsonDataExceptionN8, "missingProperty(\"request…equest_platform\", reader)");
                    throw jsonDataExceptionN8;
                }
                if (str6 == null) {
                    JsonDataException jsonDataExceptionN9 = c.n("clientId", "mobile_cap_pk_customer_request_client_id", reader);
                    s.h(jsonDataExceptionN9, "missingProperty(\"clientI…quest_client_id\", reader)");
                    throw jsonDataExceptionN9;
                }
                if (str7 == null) {
                    JsonDataException jsonDataExceptionN10 = c.n("environment", "mobile_cap_pk_customer_request_environment", reader);
                    s.h(jsonDataExceptionN10, "missingProperty(\"environ…est_environment\", reader)");
                    throw jsonDataExceptionN10;
                }
                AnalyticsCustomerRequestPayload analyticsCustomerRequestPayloadNewInstance = declaredConstructor.newInstance(str3, str4, str5, str6, str7, str8, str9, str10, aVar, aVar2, str11, strB9, strB10, strB11, strB12, strB13, aVarB3, lB, lB2, strB14, strB15, strB16, aVarB4, strB17, strB18, aVarB5, strB19, strB20, aVarB6, strB21, strB22, strB23, strB24, strB25, strB26, Integer.valueOf(i14), Integer.valueOf(i15), null);
                s.h(analyticsCustomerRequestPayloadNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
                return analyticsCustomerRequestPayloadNewInstance;
            }
            a aVar3 = aVarB2;
            switch (reader.n0(this.options)) {
                case -1:
                    reader.p0();
                    reader.r0();
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 0:
                    String strB27 = this.stringAdapter.b(reader);
                    if (strB27 == null) {
                        JsonDataException jsonDataExceptionW = c.w("sdkVersion", "mobile_cap_pk_customer_request_sdk_version", reader);
                        s.h(jsonDataExceptionW, "unexpectedNull(\"sdkVersi…est_sdk_version\", reader)");
                        throw jsonDataExceptionW;
                    }
                    str2 = strB27;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                    break;
                case 1:
                    strB = this.stringAdapter.b(reader);
                    if (strB == null) {
                        JsonDataException jsonDataExceptionW2 = c.w("clientUserAgent", "mobile_cap_pk_customer_request_client_ua", reader);
                        s.h(jsonDataExceptionW2, "unexpectedNull(\"clientUs…_ua\",\n            reader)");
                        throw jsonDataExceptionW2;
                    }
                    str2 = str3;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                    break;
                case 2:
                    strB2 = this.stringAdapter.b(reader);
                    if (strB2 == null) {
                        JsonDataException jsonDataExceptionW3 = c.w("requestPlatform", "mobile_cap_pk_customer_request_platform", reader);
                        s.h(jsonDataExceptionW3, "unexpectedNull(\"requestP…orm\",\n            reader)");
                        throw jsonDataExceptionW3;
                    }
                    str2 = str3;
                    strB = str4;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                    break;
                case 3:
                    strB3 = this.stringAdapter.b(reader);
                    if (strB3 == null) {
                        JsonDataException jsonDataExceptionW4 = c.w("clientId", "mobile_cap_pk_customer_request_client_id", reader);
                        s.h(jsonDataExceptionW4, "unexpectedNull(\"clientId…quest_client_id\", reader)");
                        throw jsonDataExceptionW4;
                    }
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                    break;
                case 4:
                    strB4 = this.stringAdapter.b(reader);
                    if (strB4 == null) {
                        JsonDataException jsonDataExceptionW5 = c.w("environment", "mobile_cap_pk_customer_request_environment", reader);
                        s.h(jsonDataExceptionW5, "unexpectedNull(\"environm…ent\",\n            reader)");
                        throw jsonDataExceptionW5;
                    }
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                    break;
                case 5:
                    strB5 = this.nullableStringAdapter.b(reader);
                    i12 &= -33;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 6:
                    strB6 = this.nullableStringAdapter.b(reader);
                    i12 &= -65;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 7:
                    strB7 = this.nullableStringAdapter.b(reader);
                    i12 &= -129;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 8:
                    aVarB = this.nullablePiiStringAdapter.b(reader);
                    i12 &= -257;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB2 = aVar3;
                    break;
                case 9:
                    aVarB2 = this.nullablePiiStringAdapter.b(reader);
                    i12 &= -513;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    break;
                case 10:
                    strB8 = this.nullableStringAdapter.b(reader);
                    i12 &= -1025;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 11:
                    strB9 = this.nullableStringAdapter.b(reader);
                    i12 &= -2049;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 12:
                    strB10 = this.nullableStringAdapter.b(reader);
                    i12 &= -4097;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 13:
                    strB11 = this.nullableStringAdapter.b(reader);
                    i12 &= -8193;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 14:
                    strB12 = this.nullableStringAdapter.b(reader);
                    i12 &= -16385;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 15:
                    strB13 = this.nullableStringAdapter.b(reader);
                    i11 = -32769;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 16:
                    aVarB3 = this.nullablePiiStringAdapter.b(reader);
                    i11 = -65537;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 17:
                    lB = this.nullableLongAdapter.b(reader);
                    i11 = -131073;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 18:
                    lB2 = this.nullableLongAdapter.b(reader);
                    i11 = -262145;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 19:
                    strB14 = this.nullableStringAdapter.b(reader);
                    i11 = -524289;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 20:
                    strB15 = this.nullableStringAdapter.b(reader);
                    i11 = -1048577;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 21:
                    strB16 = this.nullableStringAdapter.b(reader);
                    i11 = -2097153;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 22:
                    aVarB4 = this.nullablePiiStringAdapter.b(reader);
                    i11 = -4194305;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 23:
                    strB17 = this.nullableStringAdapter.b(reader);
                    i11 = -8388609;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 24:
                    strB18 = this.nullableStringAdapter.b(reader);
                    i11 = -16777217;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 25:
                    aVarB5 = this.nullablePiiStringAdapter.b(reader);
                    i11 = -33554433;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 26:
                    strB19 = this.nullableStringAdapter.b(reader);
                    i11 = -67108865;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 27:
                    strB20 = this.nullableStringAdapter.b(reader);
                    i11 = -134217729;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 28:
                    aVarB6 = this.nullablePiiStringAdapter.b(reader);
                    i11 = -268435457;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 29:
                    strB21 = this.nullableStringAdapter.b(reader);
                    i11 = -536870913;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 30:
                    strB22 = this.nullableStringAdapter.b(reader);
                    i11 = -1073741825;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 31:
                    strB23 = this.nullableStringAdapter.b(reader);
                    i11 = Integer.MAX_VALUE;
                    i12 &= i11;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 32:
                    strB24 = this.nullableStringAdapter.b(reader);
                    i13 &= -2;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 33:
                    strB25 = this.nullableStringAdapter.b(reader);
                    i13 &= -3;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                case 34:
                    strB26 = this.nullableStringAdapter.b(reader);
                    i13 &= -5;
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
                default:
                    str2 = str3;
                    strB = str4;
                    strB2 = str5;
                    strB3 = str6;
                    strB4 = str7;
                    strB5 = str8;
                    strB6 = str9;
                    strB7 = str10;
                    aVarB = aVar;
                    aVarB2 = aVar3;
                    break;
            }
        }
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, AnalyticsCustomerRequestPayload value_) throws IOException {
        s.i(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.u("mobile_cap_pk_customer_request_sdk_version");
        this.stringAdapter.h(writer, value_.getSdkVersion());
        writer.u("mobile_cap_pk_customer_request_client_ua");
        this.stringAdapter.h(writer, value_.getClientUserAgent());
        writer.u("mobile_cap_pk_customer_request_platform");
        this.stringAdapter.h(writer, value_.getRequestPlatform());
        writer.u("mobile_cap_pk_customer_request_client_id");
        this.stringAdapter.h(writer, value_.getClientId());
        writer.u("mobile_cap_pk_customer_request_environment");
        this.stringAdapter.h(writer, value_.getEnvironment());
        writer.u("mobile_cap_pk_customer_request_action");
        this.nullableStringAdapter.h(writer, value_.getAction());
        writer.u("mobile_cap_pk_customer_request_create_actions");
        this.nullableStringAdapter.h(writer, value_.getCreateActions());
        writer.u("mobile_cap_pk_customer_request_create_channel");
        this.nullableStringAdapter.h(writer, value_.getCreateChannel());
        writer.u("mobile_cap_pk_customer_request_create_redirect_url");
        this.nullablePiiStringAdapter.h(writer, value_.getCreateRedirectUrl());
        writer.u("mobile_cap_pk_customer_request_create_reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getCreateReferenceId());
        writer.u("mobile_cap_pk_customer_request_create_metadata");
        this.nullableStringAdapter.h(writer, value_.getCreateMetadata());
        writer.u("mobile_cap_pk_customer_request_status");
        this.nullableStringAdapter.h(writer, value_.getStatus());
        writer.u("mobile_cap_pk_customer_request_channel");
        this.nullableStringAdapter.h(writer, value_.getRequestChannel());
        writer.u("mobile_cap_pk_customer_request_customer_request_id");
        this.nullableStringAdapter.h(writer, value_.getRequestId());
        writer.u("mobile_cap_pk_customer_request_actions");
        this.nullableStringAdapter.h(writer, value_.getActions());
        writer.u("mobile_cap_pk_customer_request_auth_mobile_url");
        this.nullableStringAdapter.h(writer, value_.getAuthMobileUrl());
        writer.u("mobile_cap_pk_customer_request_redirect_url");
        this.nullablePiiStringAdapter.h(writer, value_.getRedirectUrl());
        writer.u("mobile_cap_pk_customer_request_created_at");
        this.nullableLongAdapter.h(writer, value_.getCreatedAt());
        writer.u("mobile_cap_pk_customer_request_updated_at");
        this.nullableLongAdapter.h(writer, value_.getUpdatedAt());
        writer.u("mobile_cap_pk_customer_request_origin_id");
        this.nullableStringAdapter.h(writer, value_.getOriginId());
        writer.u("mobile_cap_pk_customer_request_origin_type");
        this.nullableStringAdapter.h(writer, value_.getOriginType());
        writer.u("mobile_cap_pk_customer_request_grants");
        this.nullableStringAdapter.h(writer, value_.getRequestGrants());
        writer.u("mobile_cap_pk_customer_request_reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getReferenceId());
        writer.u("mobile_cap_pk_customer_request_requester_name");
        this.nullableStringAdapter.h(writer, value_.getRequesterName());
        writer.u("mobile_cap_pk_customer_request_customer_id");
        this.nullableStringAdapter.h(writer, value_.getCustomerId());
        writer.u("mobile_cap_pk_customer_request_customer_cashtag");
        this.nullablePiiStringAdapter.h(writer, value_.getCustomerCashTag());
        writer.u("mobile_cap_pk_customer_request_metadata");
        this.nullableStringAdapter.h(writer, value_.getMetadata());
        writer.u("mobile_cap_pk_customer_request_update_actions");
        this.nullableStringAdapter.h(writer, value_.getUpdateActions());
        writer.u("mobile_cap_pk_customer_request_update_reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getUpdateReferenceId());
        writer.u("mobile_cap_pk_customer_request_update_metadata");
        this.nullableStringAdapter.h(writer, value_.getUpdateMetadata());
        writer.u("mobile_cap_pk_customer_request_approved_grants");
        this.nullableStringAdapter.h(writer, value_.getApprovedGrants());
        writer.u("mobile_cap_pk_customer_request_error_category");
        this.nullableStringAdapter.h(writer, value_.getErrorCategory());
        writer.u("mobile_cap_pk_customer_request_error_code");
        this.nullableStringAdapter.h(writer, value_.getErrorCode());
        writer.u("mobile_cap_pk_customer_request_error_detail");
        this.nullableStringAdapter.h(writer, value_.getErrorDetail());
        writer.u("mobile_cap_pk_customer_request_error_field");
        this.nullableStringAdapter.h(writer, value_.getErrorField());
        writer.s();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("AnalyticsCustomerRequestPayload");
        sb2.append(')');
        String string = sb2.toString();
        s.h(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
