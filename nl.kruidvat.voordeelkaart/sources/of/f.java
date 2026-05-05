package of;

import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: ButtonComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lof/f;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lef/m;", "componentConfiguration", "Lof/e;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lef/m;)Lof/e;", "Lof/h;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public f(h commonComponentParamsMapper) {
        kotlin.jvm.internal.s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    public final ButtonComponentParams a(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, ef.m componentConfiguration) {
        boolean zBooleanValue;
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(deviceLocale, "deviceLocale");
        CommonComponentParams commonComponentParams = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams).getCommonComponentParams();
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            ef.j jVar = componentConfiguration instanceof ef.j ? (ef.j) componentConfiguration : null;
            Boolean isSubmitButtonVisible = jVar != null ? jVar.getIsSubmitButtonVisible() : null;
            if (isSubmitButtonVisible != null) {
                zBooleanValue = isSubmitButtonVisible.booleanValue();
            } else {
                Boolean isSubmitButtonVisible2 = checkoutConfiguration.getIsSubmitButtonVisible();
                zBooleanValue = isSubmitButtonVisible2 != null ? isSubmitButtonVisible2.booleanValue() : true;
            }
        }
        return new ButtonComponentParams(commonComponentParams, zBooleanValue);
    }
}
