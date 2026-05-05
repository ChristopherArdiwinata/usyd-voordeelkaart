package sc;

import ac.k;
import cc.j;
import coil3.request.NullRequestDataException;
import com.adyen.threeds2.R;
import dc.d;
import f70.k0;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.o0;
import lc.ErrorResult;
import lc.ImageRequest;
import lc.Options;
import sc.t;
import wb.h;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0002*\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u0012\u001a\u0004\u0018\u00010\u0010*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\u001c\u0010\u0018\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u00020\u0014*\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\"(\u00104\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0018\u00108\u001a\u00020\u0010*\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010<\u001a\u00020 *\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010@\u001a\u00020=*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\" \u0010G\u001a\u0004\u0018\u00010B*\u00020A8@X\u0080\u0004¢\u0006\f\u0012\u0004\bE\u0010F\u001a\u0004\bC\u0010D¨\u0006H"}, d2 = {"Ljava/io/Closeable;", "Lokio/Closeable;", "Ll30/j0;", "h", "(Ljava/io/Closeable;)V", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "i", "(Ljava/lang/AutoCloseable;)V", "Lwb/h;", "", "data", "Llc/m;", "options", "Lsc/t;", "logger", "", "tag", "q", "(Lwb/h;Ljava/lang/Object;Llc/m;Lsc/t;Ljava/lang/String;)Ljava/lang/String;", "Lwb/h$a;", "Ll30/s;", "Lcc/j$a;", "Lg40/d;", "pair", "e", "(Lwb/h$a;Ll30/s;)Lwb/h$a;", "Lac/k$a;", "factory", "d", "(Lwb/h$a;Lac/k$a;)Lwb/h$a;", "", "", "o", "(I)Z", "Lwb/h0;", "uri", "n", "(Lwb/h0;)Z", "Llc/f;", "request", "", "throwable", "Llc/e;", "c", "(Llc/f;Ljava/lang/Throwable;)Llc/e;", "Lkotlin/Function1;", "Lwb/n;", "a", "Lz30/l;", "k", "()Lz30/l;", "EMPTY_IMAGE_FACTORY", "Lac/h;", "l", "(Lac/h;)Ljava/lang/String;", "emoji", "Ldc/d$a;", "p", "(Ldc/d$a;)Z", "isPlaceholderCached", "Lwb/j;", "m", "(Ldc/d$a;)Lwb/j;", "eventListener", "Lp30/h;", "Lf70/k0;", "j", "(Lp30/h;)Lf70/k0;", "getDispatcher$annotations", "(Lp30/h;)V", "dispatcher", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<ImageRequest, wb.n> f68800a = a.f68801a;

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f68801a = new a();

        a() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ImageRequest imageRequest) {
            return null;
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68802a;

        static {
            int[] iArr = new int[ac.h.values().length];
            try {
                iArr[ac.h.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ac.h.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ac.h.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ac.h.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f68802a = iArr;
        }
    }

    public static final ErrorResult c(ImageRequest imageRequest, Throwable th2) {
        wb.n nVarA;
        if (!(th2 instanceof NullRequestDataException) || (nVarA = imageRequest.b()) == null) {
            nVarA = imageRequest.a();
        }
        return new ErrorResult(nVarA, imageRequest, th2);
    }

    public static final h.a d(h.a aVar, final k.a aVar2) {
        if (aVar2 != null) {
            aVar.q().add(0, new z30.a() { // from class: sc.f0
                @Override // z30.a
                public final Object invoke() {
                    return g0.g(aVar2);
                }
            });
        }
        return aVar;
    }

    public static final h.a e(h.a aVar, final l30.s<? extends j.a<?>, ? extends g40.d<?>> sVar) {
        if (sVar != null) {
            aVar.r().add(0, new z30.a() { // from class: sc.e0
                @Override // z30.a
                public final Object invoke() {
                    return g0.f(sVar);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(l30.s sVar) {
        return kotlin.collections.u.e(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(k.a aVar) {
        return kotlin.collections.u.e(aVar);
    }

    public static final void h(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final void i(AutoCloseable autoCloseable) {
        try {
            t0.i.a(autoCloseable);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final k0 j(p30.h hVar) {
        return (k0) hVar.get(k0.INSTANCE);
    }

    public static final z30.l<ImageRequest, wb.n> k() {
        return f68800a;
    }

    public static final String l(ac.h hVar) {
        int i11 = b.f68802a[hVar.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return "🧠";
        }
        if (i11 == 3) {
            return "💾";
        }
        if (i11 == 4) {
            return "☁️";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final wb.j m(d.a aVar) {
        return aVar instanceof dc.e ? ((dc.e) aVar).getEventListener() : wb.j.f83653b;
    }

    public static final boolean n(wb.h0 h0Var) {
        return ((h0Var.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String() != null && !kotlin.jvm.internal.s.e(h0Var.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String(), "file")) || h0Var.getPath() == null || h0.h(h0Var)) ? false : true;
    }

    public static final boolean o(int i11) {
        return i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE;
    }

    public static final boolean p(d.a aVar) {
        return (aVar instanceof dc.e) && ((dc.e) aVar).getIsPlaceholderCached();
    }

    public static final String q(wb.h hVar, Object obj, Options options, t tVar, String str) {
        List<l30.s<ec.c<? extends Object>, g40.d<? extends Object>>> listH = hVar.h();
        int size = listH.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            l30.s<ec.c<? extends Object>, g40.d<? extends Object>> sVar = listH.get(i11);
            ec.c<? extends Object> cVarA = sVar.a();
            if (sVar.b().s(obj)) {
                kotlin.jvm.internal.s.g(cVarA, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strA = cVarA.a(obj, options);
                if (strA != null) {
                    return strA;
                }
                z11 = true;
            }
        }
        if (!z11 && tVar != null) {
            t.a aVar = t.a.Warn;
            if (tVar.a().compareTo(aVar) <= 0) {
                tVar.b(str, aVar, "No keyer is registered for data with type '" + o0.c(obj.getClass()).u() + "'. Register Keyer<" + o0.c(obj.getClass()).u() + "> in the component registry to cache the output image in the memory cache.", null);
            }
        }
        return null;
    }
}
