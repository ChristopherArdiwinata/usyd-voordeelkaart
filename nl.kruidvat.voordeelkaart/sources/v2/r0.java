package v2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J;\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJa\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lv2/r0;", "", "key", "contentType", "Lkotlin/Function1;", "Lv2/f;", "Ll30/j0;", "content", "d", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/q;)V", "", "count", "Lkotlin/Function2;", "itemContent", "c", "(ILz30/l;Lz30/l;Lz30/r;)V", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/r;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface r0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77307a = new a();

        a() {
        }

        public final Void a(int i11) {
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static /* synthetic */ void e(r0 r0Var, Object obj, Object obj2, z30.r rVar, int i11, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            obj2 = null;
        }
        r0Var.j(obj, obj2, rVar);
    }

    static /* synthetic */ void g(r0 r0Var, Object obj, Object obj2, z30.q qVar, int i11, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            obj2 = null;
        }
        r0Var.d(obj, obj2, qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void i(r0 r0Var, int i11, z30.l lVar, z30.l lVar2, z30.r rVar, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i12 & 2) != 0) {
            lVar = null;
        }
        if ((i12 & 4) != 0) {
            lVar2 = a.f77307a;
        }
        r0Var.c(i11, lVar, lVar2, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static l30.j0 k(z30.r rVar, f fVar, InterfaceC3901q interfaceC3901q, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(fVar) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1691919627, i11, -1, "androidx.compose.foundation.lazy.LazyListScope.stickyHeader.<anonymous> (LazyDsl.kt:148)");
            }
            rVar.f(fVar, 0, interfaceC3901q, Integer.valueOf((i11 & 14) | 48));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    default void c(int count, z30.l<? super Integer, ? extends Object> key, z30.l<? super Integer, ? extends Object> contentType, z30.r<? super f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> itemContent) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void d(Object key, Object contentType, z30.q<? super f, ? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void j(Object key, Object contentType, final z30.r<? super f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        d(key, contentType, h4.m.c(1691919627, true, new z30.q() { // from class: v2.q0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return r0.k(content, (f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }));
    }
}
