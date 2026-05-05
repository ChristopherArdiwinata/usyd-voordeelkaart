package wb;

import ac.k;
import cc.SourceFetchResult;
import cc.j;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lc.Options;
import wb.h;

/* JADX INFO: compiled from: ComponentRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001'BÃ\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u00124\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u0002\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*RD\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010(R(\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R=\u00103\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u0010*R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u00102\u001a\u0004\b0\u0010*¨\u00065"}, d2 = {"Lwb/h;", "", "", "Ldc/d;", "interceptors", "Ll30/s;", "Lfc/c;", "Lg40/d;", "mappers", "Lec/c;", "keyers", "Lkotlin/Function0;", "Lcc/j$a;", "lazyFetcherFactories", "Lac/k$a;", "lazyDecoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Llc/m;", "options", "j", "(Ljava/lang/Object;Llc/m;)Ljava/lang/Object;", "Lwb/s;", "imageLoader", "", "startIndex", "Lcc/j;", "m", "(Ljava/lang/Object;Llc/m;Lwb/s;I)Ll30/s;", "Lcc/o;", "result", "Lac/k;", "l", "(Lcc/o;Llc/m;Lwb/s;I)Ll30/s;", "Lwb/h$a;", "k", "()Lwb/h$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "i", "c", "h", "d", "e", "f", "Ll30/m;", "fetcherFactories", "decoderFactories", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<dc.d> interceptors;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<l30.s<fc.c<? extends Object, ? extends Object>, g40.d<? extends Object>>> mappers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<l30.s<ec.c<? extends Object>, g40.d<? extends Object>>> keyers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends z30.a<? extends List<? extends l30.s<? extends j.a<? extends Object>, ? extends g40.d<? extends Object>>>>> lazyFetcherFactories;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<? extends z30.a<? extends List<? extends k.a>>> lazyDecoderFactories;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m fetcherFactories;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m decoderFactories;

    public /* synthetic */ h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(h hVar) {
        List<? extends z30.a<? extends List<? extends k.a>>> list = hVar.lazyDecoderFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            kotlin.collections.u.D(arrayList, list.get(i11).invoke());
        }
        hVar.lazyDecoderFactories = kotlin.collections.u.n();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(h hVar) {
        List<? extends z30.a<? extends List<? extends l30.s<? extends j.a<? extends Object>, ? extends g40.d<? extends Object>>>>> list = hVar.lazyFetcherFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            kotlin.collections.u.D(arrayList, list.get(i11).invoke());
        }
        hVar.lazyFetcherFactories = kotlin.collections.u.n();
        return arrayList;
    }

    public final List<k.a> e() {
        return (List) this.decoderFactories.getValue();
    }

    public final List<l30.s<j.a<? extends Object>, g40.d<? extends Object>>> f() {
        return (List) this.fetcherFactories.getValue();
    }

    public final List<dc.d> g() {
        return this.interceptors;
    }

    public final List<l30.s<ec.c<? extends Object>, g40.d<? extends Object>>> h() {
        return this.keyers;
    }

    public final List<l30.s<fc.c<? extends Object, ? extends Object>, g40.d<? extends Object>>> i() {
        return this.mappers;
    }

    public final Object j(Object data, Options options) {
        List<l30.s<fc.c<? extends Object, ? extends Object>, g40.d<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            l30.s<fc.c<? extends Object, ? extends Object>, g40.d<? extends Object>> sVar = list.get(i11);
            fc.c<? extends Object, ? extends Object> cVarA = sVar.a();
            if (sVar.b().s(data)) {
                kotlin.jvm.internal.s.g(cVarA, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objA = cVarA.a(data, options);
                if (objA != null) {
                    data = objA;
                }
            }
        }
        return data;
    }

    public final a k() {
        return new a(this);
    }

    public final l30.s<ac.k, Integer> l(SourceFetchResult result, Options options, s imageLoader, int startIndex) {
        int size = e().size();
        while (startIndex < size) {
            ac.k kVarA = e().get(startIndex).a(result, options, imageLoader);
            if (kVarA != null) {
                return l30.z.a(kVarA, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    public final l30.s<cc.j, Integer> m(Object data, Options options, s imageLoader, int startIndex) {
        int size = f().size();
        while (startIndex < size) {
            l30.s<j.a<? extends Object>, g40.d<? extends Object>> sVar = f().get(startIndex);
            j.a<? extends Object> aVarA = sVar.a();
            if (sVar.b().s(data)) {
                kotlin.jvm.internal.s.g(aVarA, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                cc.j jVarA = aVarA.a(data, options, imageLoader);
                if (jVarA != null) {
                    return l30.z.a(jVarA, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(List<? extends dc.d> list, List<? extends l30.s<? extends fc.c<? extends Object, ? extends Object>, ? extends g40.d<? extends Object>>> list2, List<? extends l30.s<? extends ec.c<? extends Object>, ? extends g40.d<? extends Object>>> list3, List<? extends z30.a<? extends List<? extends l30.s<? extends j.a<? extends Object>, ? extends g40.d<? extends Object>>>>> list4, List<? extends z30.a<? extends List<? extends k.a>>> list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.lazyFetcherFactories = list4;
        this.lazyDecoderFactories = list5;
        this.fetcherFactories = l30.n.b(new z30.a() { // from class: wb.b
            @Override // z30.a
            public final Object invoke() {
                return h.d(this.f83620a);
            }
        });
        this.decoderFactories = l30.n.b(new z30.a() { // from class: wb.c
            @Override // z30.a
            public final Object invoke() {
                return h.c(this.f83621a);
            }
        });
    }

    /* JADX INFO: compiled from: ComponentRegistry.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001d\u001a\u00020\u00002.\u0010\u0017\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a¢\u0006\u0004\b\"\u0010\u001eJ\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R@\u0010-\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R<\u00100\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)RH\u00103\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R,\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)¨\u00067"}, d2 = {"Lwb/h$a;", "", "<init>", "()V", "Lwb/h;", "registry", "(Lwb/h;)V", "Ldc/d;", "interceptor", "i", "(Ldc/d;)Lwb/h$a;", "T", "Lfc/c;", "mapper", "Lg40/d;", "type", "k", "(Lfc/c;Lg40/d;)Lwb/h$a;", "Lec/c;", "keyer", "j", "(Lec/c;Lg40/d;)Lwb/h$a;", "Lcc/j$a;", "factory", "h", "(Lcc/j$a;Lg40/d;)Lwb/h$a;", "Lkotlin/Function0;", "", "Ll30/s;", "o", "(Lz30/a;)Lwb/h$a;", "Lac/k$a;", "g", "(Lac/k$a;)Lwb/h$a;", "n", "p", "()Lwb/h;", "", "a", "Ljava/util/List;", "getInterceptors$coil_core_release", "()Ljava/util/List;", "interceptors", "b", "getMappers$coil_core_release", "mappers", "c", "getKeyers$coil_core_release", "keyers", "d", "r", "lazyFetcherFactories", "e", "q", "lazyDecoderFactories", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<dc.d> interceptors;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<l30.s<fc.c<? extends Object, ?>, g40.d<? extends Object>>> mappers;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<l30.s<ec.c<? extends Object>, g40.d<? extends Object>>> keyers;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<z30.a<List<l30.s<j.a<? extends Object>, g40.d<? extends Object>>>>> lazyFetcherFactories;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List<z30.a<List<k.a>>> lazyDecoderFactories;

        public a() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.lazyFetcherFactories = new ArrayList();
            this.lazyDecoderFactories = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(l30.s sVar) {
            return kotlin.collections.u.e(sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(k.a aVar) {
            return kotlin.collections.u.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List l(k.a aVar) {
            return kotlin.collections.u.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List m(j.a aVar, g40.d dVar) {
            return kotlin.collections.u.e(l30.z.a(aVar, dVar));
        }

        public final a g(final k.a factory) {
            this.lazyDecoderFactories.add(new z30.a() { // from class: wb.e
                @Override // z30.a
                public final Object invoke() {
                    return h.a.l(factory);
                }
            });
            return this;
        }

        public final <T> a h(final j.a<T> factory, final g40.d<T> type) {
            this.lazyFetcherFactories.add(new z30.a() { // from class: wb.d
                @Override // z30.a
                public final Object invoke() {
                    return h.a.m(factory, type);
                }
            });
            return this;
        }

        public final a i(dc.d interceptor) {
            this.interceptors.add(interceptor);
            return this;
        }

        public final <T> a j(ec.c<T> keyer, g40.d<T> type) {
            this.keyers.add(l30.z.a(keyer, type));
            return this;
        }

        public final <T> a k(fc.c<T, ?> mapper, g40.d<T> type) {
            this.mappers.add(l30.z.a(mapper, type));
            return this;
        }

        public final a n(z30.a<? extends List<? extends k.a>> factory) {
            this.lazyDecoderFactories.add(factory);
            return this;
        }

        public final a o(z30.a<? extends List<? extends l30.s<? extends j.a<? extends Object>, ? extends g40.d<? extends Object>>>> factory) {
            this.lazyFetcherFactories.add(factory);
            return this;
        }

        public final h p() {
            return new h(sc.c.c(this.interceptors), sc.c.c(this.mappers), sc.c.c(this.keyers), sc.c.c(this.lazyFetcherFactories), sc.c.c(this.lazyDecoderFactories), null);
        }

        public final List<z30.a<List<k.a>>> q() {
            return this.lazyDecoderFactories;
        }

        public final List<z30.a<List<l30.s<j.a<? extends Object>, g40.d<? extends Object>>>>> r() {
            return this.lazyFetcherFactories;
        }

        public a(h hVar) {
            this.interceptors = kotlin.collections.u.n1(hVar.g());
            this.mappers = kotlin.collections.u.n1(hVar.i());
            this.keyers = kotlin.collections.u.n1(hVar.h());
            List<l30.s<j.a<? extends Object>, g40.d<? extends Object>>> listF = hVar.f();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                final l30.s sVar = (l30.s) it.next();
                arrayList.add(new z30.a() { // from class: wb.f
                    @Override // z30.a
                    public final Object invoke() {
                        return h.a.e(sVar);
                    }
                });
            }
            this.lazyFetcherFactories = arrayList;
            List<k.a> listE = hVar.e();
            ArrayList arrayList2 = new ArrayList();
            for (final k.a aVar : listE) {
                arrayList2.add(new z30.a() { // from class: wb.g
                    @Override // z30.a
                    public final Object invoke() {
                        return h.a.f(aVar);
                    }
                });
            }
            this.lazyDecoderFactories = arrayList2;
        }
    }

    public h() {
        this(kotlin.collections.u.n(), kotlin.collections.u.n(), kotlin.collections.u.n(), kotlin.collections.u.n(), kotlin.collections.u.n());
    }
}
