package na0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfMapping;
import com.ovolab.aswgandalf.model.GandalfTemplate;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GandalMappingRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00110\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019¨\u0006\u001b"}, d2 = {"Lna0/p;", "", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "<init>", "(Lcom/ovolab/aswgandalf/repository/e;)V", "", "url", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/ovolab/aswgandalf/model/GandalfMapping;", "c", "(Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfMapping;", "Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "template", "a", "(Lcom/ovolab/aswgandalf/model/GandalfTemplate;)Lcom/ovolab/aswgandalf/model/GandalfMapping;", "", "b", "(Lcom/ovolab/aswgandalf/model/GandalfTemplate;)Ljava/util/List;", "Ll30/j0;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/aswgandalf/repository/e;", "Li70/b0;", "Li70/b0;", "_mapping", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.ovolab.aswgandalf.repository.e gandalfRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<GandalfMapping>> _mapping;

    /* JADX INFO: compiled from: GandalMappingRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.GandalfMappingRepository", f = "GandalMappingRepository.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle}, m = "load", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f52026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f52027d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f52029f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52027d = obj;
            this.f52029f |= Integer.MIN_VALUE;
            return p.this.d(this);
        }
    }

    public p(com.ovolab.aswgandalf.repository.e gandalfRepository) {
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        this.gandalfRepository = gandalfRepository;
        this._mapping = r0.a(kotlin.collections.u.n());
    }

    private final String e(String url) {
        String strP;
        if (url == null || (strP = x60.r.P(url, "/", "", false, 4, null)) == null || x60.r.q0(strP)) {
            return null;
        }
        return strP;
    }

    public final GandalfMapping a(GandalfTemplate template) {
        Object next;
        kotlin.jvm.internal.s.i(template, "template");
        Iterator<T> it = this._mapping.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.s.e(((GandalfMapping) next).getTemplate(), template.getCode())) {
                break;
            }
        }
        return (GandalfMapping) next;
    }

    public final List<GandalfMapping> b(GandalfTemplate template) {
        kotlin.jvm.internal.s.i(template, "template");
        List<GandalfMapping> value = this._mapping.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (kotlin.jvm.internal.s.e(((GandalfMapping) obj).getTemplate(), template.getCode())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final GandalfMapping c(String url) {
        kotlin.jvm.internal.s.i(url, "url");
        String strE = e(url);
        Object obj = null;
        if (strE == null) {
            return null;
        }
        Iterator<T> it = this._mapping.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strE2 = e(((GandalfMapping) next).getHybrisUrlMapping());
            if (strE2 == null ? false : kotlin.jvm.internal.s.e(strE, strE2)) {
                obj = next;
                break;
            }
        }
        return (GandalfMapping) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super l30.j0> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof na0.p.a
            if (r0 == 0) goto L13
            r0 = r11
            na0.p$a r0 = (na0.p.a) r0
            int r1 = r0.f52029f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52029f = r1
            goto L18
        L13:
            na0.p$a r0 = new na0.p$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f52027d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52029f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f52024a
            java.lang.String r0 = (java.lang.String) r0
            l30.v.b(r11)
            goto L84
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L35:
            l30.v.b(r11)
            nl.kruidvat.customer.app.core.KVApp$a r11 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r2 = r11.get()
            nl.kruidvat.customer.app.core.KVApp r2 = (nl.kruidvat.customer.app.core.KVApp) r2
            aa0.a r4 = aa0.a.GandalfMappingUrl
            java.lang.String r2 = r2.J(r4)
            if (r2 == 0) goto L8b
            com.ovolab.asw.consumer2.app.ConsumerApp r11 = r11.get()
            nl.kruidvat.customer.app.core.KVApp r11 = (nl.kruidvat.customer.app.core.KVApp) r11
            aa0.a r4 = aa0.a.GandalfMappingCacheSeconds
            java.lang.Object r11 = r11.E(r4)
            java.lang.Double r11 = (java.lang.Double) r11
            if (r11 == 0) goto L5d
            double r4 = r11.doubleValue()
            goto L62
        L5d:
            r4 = 4643985272004935680(0x4072c00000000000, double:300.0)
        L62:
            com.ovolab.aswgandalf.repository.e r11 = r10.gandalfRepository
            com.ovolab.aswgandalf.repository.b r6 = new com.ovolab.aswgandalf.repository.b
            com.ovolab.aswgandalf.repository.b$a r7 = com.ovolab.aswgandalf.repository.CachePolicy.a.CACHED
            r8 = 1000(0x3e8, float:1.401E-42)
            double r8 = (double) r8
            double r8 = r8 * r4
            long r8 = (long) r8
            r6.<init>(r7, r8)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r2)
            r0.f52024a = r7
            r7 = 0
            r0.f52025b = r7
            r0.f52026c = r4
            r0.f52029f = r3
            java.lang.Object r11 = r11.g(r2, r6, r0)
            if (r11 != r1) goto L84
            return r1
        L84:
            java.util.List r11 = (java.util.List) r11
            i70.b0<java.util.List<com.ovolab.aswgandalf.model.GandalfMapping>> r0 = r10._mapping
            r0.setValue(r11)
        L8b:
            l30.j0 r11 = l30.j0.f45804a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.p.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
