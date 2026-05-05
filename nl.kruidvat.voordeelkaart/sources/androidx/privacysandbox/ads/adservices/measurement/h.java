package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: MeasurementManagerImplCommon.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0097@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0018H\u0097@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0097@¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/h;", "Landroidx/privacysandbox/ads/adservices/measurement/b;", "Landroid/adservices/measurement/MeasurementManager;", "mMeasurementManager", "<init>", "(Landroid/adservices/measurement/MeasurementManager;)V", "Landroidx/privacysandbox/ads/adservices/measurement/a;", "deletionRequest", "Ll30/j0;", "a", "(Landroidx/privacysandbox/ads/adservices/measurement/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "c", "(Landroid/net/Uri;Landroid/view/InputEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trigger", "e", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/j;", "request", "f", "(Landroidx/privacysandbox/ads/adservices/measurement/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/i;", "d", "(Landroidx/privacysandbox/ads/adservices/measurement/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/k;", "g", "(Landroidx/privacysandbox/ads/adservices/measurement/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/measurement/MeasurementManager;", "i", "()Landroid/adservices/measurement/MeasurementManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MeasurementManager mMeasurementManager;

    /* JADX INFO: compiled from: MeasurementManagerImplCommon.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", f = "MeasurementManagerImplCommon.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f7903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f7904d;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeasurementManagerImplCommon.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4$1$1", f = "MeasurementManagerImplCommon.kt", l = {131}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
        static final class C0106a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7905a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7906b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f7907c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f7908d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ h f7909e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Uri f7910f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ i f7911g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0106a(h hVar, Uri uri, i iVar, Continuation<? super C0106a> continuation) {
                super(2, continuation);
                this.f7909e = hVar;
                this.f7910f = uri;
                this.f7911g = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0106a(this.f7909e, this.f7910f, this.f7911g, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0106a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f7908d;
                if (i11 == 0) {
                    v.b(obj);
                    h hVar = this.f7909e;
                    Uri uri = this.f7910f;
                    i iVar = this.f7911g;
                    this.f7905a = hVar;
                    this.f7906b = uri;
                    this.f7907c = iVar;
                    this.f7908d = 1;
                    f70.p pVar = new f70.p(q30.b.c(this), 1);
                    pVar.B();
                    hVar.getMMeasurementManager().registerSource(uri, iVar.getInputEvent(), new g(), j7.i.a(pVar));
                    Object objU = pVar.u();
                    if (objU == q30.b.f()) {
                        kotlin.coroutines.jvm.internal.h.c(this);
                    }
                    if (objU == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar, h hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7903c = iVar;
            this.f7904d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f7903c, this.f7904d, continuation);
            aVar.f7902b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f7901a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            o0 o0Var = (o0) this.f7902b;
            List<Uri> listB = this.f7903c.b();
            h hVar = this.f7904d;
            i iVar = this.f7903c;
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                f70.k.d(o0Var, null, null, new C0106a(hVar, (Uri) it.next(), iVar, null), 3, null);
            }
            return j0.f45804a;
        }
    }

    public h(MeasurementManager mMeasurementManager) {
        s.i(mMeasurementManager, "mMeasurementManager");
        this.mMeasurementManager = mMeasurementManager;
    }

    static /* synthetic */ Object h(h hVar, androidx.privacysandbox.ads.adservices.measurement.a aVar, Continuation<? super j0> continuation) {
        new f70.p(q30.b.c(continuation), 1).B();
        hVar.getMMeasurementManager();
        throw null;
    }

    static /* synthetic */ Object j(h hVar, Continuation<? super Integer> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        hVar.getMMeasurementManager().getMeasurementApiStatus(new g(), j7.i.a(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    static /* synthetic */ Object k(h hVar, Uri uri, InputEvent inputEvent, Continuation<? super j0> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        hVar.getMMeasurementManager().registerSource(uri, inputEvent, new g(), j7.i.a(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : j0.f45804a;
    }

    static /* synthetic */ Object l(h hVar, i iVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(iVar, hVar, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    static /* synthetic */ Object m(h hVar, Uri uri, Continuation<? super j0> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        hVar.getMMeasurementManager().registerTrigger(uri, new g(), j7.i.a(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : j0.f45804a;
    }

    static /* synthetic */ Object n(h hVar, j jVar, Continuation<? super j0> continuation) {
        new f70.p(q30.b.c(continuation), 1).B();
        hVar.getMMeasurementManager();
        throw null;
    }

    static /* synthetic */ Object o(h hVar, k kVar, Continuation<? super j0> continuation) {
        new f70.p(q30.b.c(continuation), 1).B();
        hVar.getMMeasurementManager();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object a(androidx.privacysandbox.ads.adservices.measurement.a aVar, Continuation<? super j0> continuation) {
        return h(this, aVar, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object b(Continuation<? super Integer> continuation) {
        return j(this, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object c(Uri uri, InputEvent inputEvent, Continuation<? super j0> continuation) {
        return k(this, uri, inputEvent, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object d(i iVar, Continuation<? super j0> continuation) {
        return l(this, iVar, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object e(Uri uri, Continuation<? super j0> continuation) {
        return m(this, uri, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object f(j jVar, Continuation<? super j0> continuation) {
        return n(this, jVar, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object g(k kVar, Continuation<? super j0> continuation) {
        return o(this, kVar, continuation);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    protected final MeasurementManager getMMeasurementManager() {
        return this.mMeasurementManager;
    }
}
