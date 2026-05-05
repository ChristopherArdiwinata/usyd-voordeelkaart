package wb;

import ac.k;
import cc.c;
import cc.g;
import cc.j;
import cc.k;
import com.adyen.threeds2.R;
import f70.l0;
import f70.o0;
import f70.p0;
import f70.w2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import wb.h;
import wb.w;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lsc/t;", "logger", "Lf70/o0;", "c", "(Lsc/t;)Lf70/o0;", "Lwb/h$a;", "Lwb/w$a;", "options", "f", "(Lwb/h$a;Lwb/w$a;)Lwb/h$a;", "e", "(Lwb/h$a;)Lwb/h$a;", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"wb/z$a", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends p30.a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sc.t f83722a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0.Companion companion, sc.t tVar) {
            super(companion);
            this.f83722a = tVar;
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            sc.t tVar = this.f83722a;
            if (tVar != null) {
                sc.u.a(tVar, "RealImageLoader", exception);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((sc.i) t12).a()), Integer.valueOf(((sc.i) t11).a()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((sc.f) t12).a()), Integer.valueOf(((sc.f) t11).a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 c(sc.t tVar) {
        return p0.a(w2.b(null, 1, null).plus(new a(l0.INSTANCE, tVar)));
    }

    public static final h.a e(h.a aVar) {
        return aVar.k(new fc.f(), kotlin.jvm.internal.o0.c(String.class)).k(new fc.d(), kotlin.jvm.internal.o0.c(jf0.f0.class)).j(new ec.b(), kotlin.jvm.internal.o0.c(h0.class)).j(new ec.d(), kotlin.jvm.internal.o0.c(h0.class)).h(new k.a(), kotlin.jvm.internal.o0.c(h0.class)).h(new c.a(), kotlin.jvm.internal.o0.c(byte[].class)).h(new g.b(), kotlin.jvm.internal.o0.c(h0.class));
    }

    public static final h.a f(h.a aVar, w.Options options) {
        if (t.a(options)) {
            aVar.o(new z30.a() { // from class: wb.x
                @Override // z30.a
                public final Object invoke() {
                    return z.g();
                }
            });
            aVar.n(new z30.a() { // from class: wb.y
                @Override // z30.a
                public final Object invoke() {
                    return z.h();
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g() {
        g40.d dVarType;
        List listY0 = kotlin.collections.u.Y0(sc.b0.f68795a.f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listY0.size();
        for (int i11 = 0; i11 < size; i11++) {
            sc.i iVar = (sc.i) listY0.get(i11);
            kotlin.jvm.internal.s.g(iVar, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            j.a aVarB = iVar.b();
            l30.s sVarA = null;
            if (aVarB != null && (dVarType = iVar.type()) != null) {
                sVarA = l30.z.a(aVarB, dVarType);
            }
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h() {
        List listY0 = kotlin.collections.u.Y0(sc.b0.f68795a.e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listY0.size();
        for (int i11 = 0; i11 < size; i11++) {
            k.a aVarB = ((sc.f) listY0.get(i11)).b();
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        return arrayList;
    }
}
