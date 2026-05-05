package kotlin;

import com.adyen.threeds2.R;
import f2.g1;
import f2.t0;
import h4.m;
import k4.g;
import kotlin.C3655j0;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: x2.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0018R\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Lx2/j0;", "", "Lk4/g;", "saveableStateHolder", "Lkotlin/Function0;", "Lx2/n0;", "itemProvider", "<init>", "(Lk4/g;Lz30/a;)V", "key", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "index", "contentType", "Ll30/j0;", "b", "(ILjava/lang/Object;Ljava/lang/Object;)Lz30/p;", "a", "Lk4/g;", "Lz30/a;", "d", "()Lz30/a;", "Lf2/t0;", "Lx2/j0$a;", "Lf2/t0;", "lambdasCache", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3655j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g saveableStateHolder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<InterfaceC3671n0> itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, a> lambdasCache = g1.c();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2.j0$a */
    /* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lx2/j0$a;", "", "", "index", "key", "contentType", "<init>", "(Lx2/j0;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "Ll30/j0;", "d", "()Lz30/p;", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "h", "value", "c", "I", "i", "()I", "Lz30/p;", "_content", "g", "content", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Object key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object contentType;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private p<? super InterfaceC3901q, ? super Integer, j0> _content;

        /* JADX INFO: renamed from: x2.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x2/j0$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1266a implements InterfaceC3805c1 {
            public C1266a() {
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                a.this._content = null;
            }
        }

        public a(int i11, Object obj, Object obj2) {
            this.key = obj;
            this.contentType = obj2;
            this.index = i11;
        }

        private final p<InterfaceC3901q, Integer, j0> d() {
            final C3655j0 c3655j0 = C3655j0.this;
            return m.c(818252804, true, new p() { // from class: x2.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3655j0.a.e(c3655j0, this, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 e(C3655j0 c3655j0, final a aVar, InterfaceC3901q interfaceC3901q, int i11) {
            InterfaceC3901q interfaceC3901q2;
            if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                if (C3804c0.m()) {
                    C3804c0.q(818252804, i11, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)");
                }
                InterfaceC3671n0 interfaceC3671n0Invoke = c3655j0.d().invoke();
                int iC = aVar.index;
                if ((iC >= interfaceC3671n0Invoke.a() || !s.e(interfaceC3671n0Invoke.d(iC), aVar.key)) && (iC = interfaceC3671n0Invoke.c(aVar.key)) != -1) {
                    aVar.index = iC;
                }
                int i12 = iC;
                if (i12 != -1) {
                    interfaceC3901q.Y(-1664741271);
                    interfaceC3901q2 = interfaceC3901q;
                    C3667m0.c(interfaceC3671n0Invoke, C3626c3.a(c3655j0.saveableStateHolder), i12, C3626c3.a(aVar.key), interfaceC3901q2, 0);
                } else {
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.Y(-1668376610);
                }
                interfaceC3901q2.R();
                Object obj = aVar.key;
                boolean zG = interfaceC3901q2.G(aVar);
                Object objE = interfaceC3901q2.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: x2.i0
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return C3655j0.a.f(this.f85435a, (C3812d1) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3833g1.c(obj, (l) objE, interfaceC3901q2, 0);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            } else {
                interfaceC3901q.N();
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC3805c1 f(a aVar, C3812d1 c3812d1) {
            return aVar.new C1266a();
        }

        public final p<InterfaceC3901q, Integer, j0> g() {
            p pVar = this._content;
            if (pVar != null) {
                return pVar;
            }
            p<InterfaceC3901q, Integer, j0> pVarD = d();
            this._content = pVarD;
            return pVarD;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Object getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3655j0(g gVar, z30.a<? extends InterfaceC3671n0> aVar) {
        this.saveableStateHolder = gVar;
        this.itemProvider = aVar;
    }

    public final p<InterfaceC3901q, Integer, j0> b(int index, Object key, Object contentType) {
        a aVarE = this.lambdasCache.e(key);
        if (aVarE != null && aVarE.getIndex() == index && s.e(aVarE.getContentType(), contentType)) {
            return aVarE.g();
        }
        a aVar = new a(index, key, contentType);
        this.lambdasCache.x(key, aVar);
        return aVar.g();
    }

    public final Object c(Object key) {
        if (key == null) {
            return null;
        }
        a aVarE = this.lambdasCache.e(key);
        if (aVarE != null) {
            return aVarE.getContentType();
        }
        InterfaceC3671n0 interfaceC3671n0Invoke = this.itemProvider.invoke();
        int iC = interfaceC3671n0Invoke.c(key);
        if (iC != -1) {
            return interfaceC3671n0Invoke.f(iC);
        }
        return null;
    }

    public final z30.a<InterfaceC3671n0> d() {
        return this.itemProvider;
    }
}
