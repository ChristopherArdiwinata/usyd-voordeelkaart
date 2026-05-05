package w2;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001JS\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u007f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lw2/x0;", "", "key", "Lkotlin/Function1;", "Lw2/b0;", "Lw2/c;", "span", "contentType", "Lw2/z;", "Ll30/j0;", "content", "a", "(Ljava/lang/Object;Lz30/l;Ljava/lang/Object;Lz30/q;)V", "", "count", "Lkotlin/Function2;", "itemContent", "f", "(ILz30/l;Lz30/p;Lz30/l;Lz30/r;)V", "Lw2/p;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface x0 {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void h(x0 x0Var, Object obj, z30.l lVar, Object obj2, z30.q qVar, int i11, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        if ((i11 & 4) != 0) {
            obj2 = null;
        }
        x0Var.a(obj, lVar, obj2, qVar);
    }

    void a(Object key, z30.l<? super b0, c> span, Object contentType, z30.q<? super z, ? super InterfaceC3901q, ? super Integer, l30.j0> content);

    void f(int count, z30.l<? super Integer, ? extends Object> key, z30.p<? super b0, ? super Integer, c> span, z30.l<? super Integer, ? extends Object> contentType, z30.r<? super z, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> itemContent);
}
