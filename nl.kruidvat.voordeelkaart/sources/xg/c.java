package xg;

import com.adyen.threeds2.R;
import df.l;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardComponentCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lxg/c;", "Ldf/l;", "Lxg/d;", "Ll30/j0;", "q", "()V", "Ldf/o;", "paymentComponentState", "r", "(Ldf/o;)V", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends l<GiftCardComponentState> {

    /* JADX INFO: compiled from: GiftCardComponentCallback.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static void a(c cVar, String requiredPermission, sf.f permissionCallback) {
            s.i(requiredPermission, "requiredPermission");
            s.i(permissionCallback, "permissionCallback");
            l.a.a(cVar, requiredPermission, permissionCallback);
        }

        public static void b(c cVar, GiftCardComponentState state) {
            s.i(state, "state");
            l.a.b(cVar, state);
        }
    }

    void q();

    void r(o<?> paymentComponentState);
}
