package df;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.threeds2.R;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ComponentCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0007J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ldf/l;", "Ldf/o;", "T", "Lef/g;", "state", "Ll30/j0;", "p", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "Ldf/m;", "componentError", "b", "(Ldf/m;)V", "j", "", "requiredPermission", "Lsf/f;", "permissionCallback", "c", "(Ljava/lang/String;Lsf/f;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface l<T extends o<?>> extends ef.g {

    /* JADX INFO: compiled from: ComponentCallback.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <T extends o<?>> void a(l<T> lVar, String requiredPermission, sf.f permissionCallback) {
            s.i(requiredPermission, "requiredPermission");
            s.i(permissionCallback, "permissionCallback");
            permissionCallback.b(requiredPermission);
        }

        public static <T extends o<?>> void b(l<T> lVar, T state) {
            s.i(state, "state");
        }
    }

    void a(ActionComponentData actionComponentData);

    void b(m componentError);

    void c(String requiredPermission, sf.f permissionCallback);

    void j(T state);

    void p(T state);
}
