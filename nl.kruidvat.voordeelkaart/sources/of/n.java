package of;

import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: GenericComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lof/n;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lof/m;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lof/m;", "Lof/h;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public n(h commonComponentParamsMapper) {
        kotlin.jvm.internal.s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    public final GenericComponentParams a(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(deviceLocale, "deviceLocale");
        return new GenericComponentParams(this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams).getCommonComponentParams());
    }
}
