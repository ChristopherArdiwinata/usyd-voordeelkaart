package v2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3941v4;
import kotlin.InterfaceC3834g2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lv2/g;", "Lv2/f;", "<init>", "()V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Ll30/j0;", "e", "(II)V", "Lo4/m;", "", "fraction", "a", "(Lo4/m;F)Lo4/m;", "d", "Lz3/g2;", "Lz3/g2;", "maxWidthState", "b", "maxHeightState", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3834g2 maxWidthState = C3941v4.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3834g2 maxHeightState = C3941v4.a(Integer.MAX_VALUE);

    @Override // v2.f
    public o4.m a(o4.m mVar, float f11) {
        return mVar.x(new e1(f11, this.maxWidthState, this.maxHeightState, "fillParentMaxSize"));
    }

    @Override // v2.f
    public o4.m d(o4.m mVar, float f11) {
        return mVar.x(new e1(f11, this.maxWidthState, null, "fillParentMaxWidth", 4, null));
    }

    public final void e(int width, int height) {
        this.maxWidthState.k(width);
        this.maxHeightState.k(height);
    }
}
