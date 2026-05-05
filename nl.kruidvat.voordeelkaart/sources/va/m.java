package va;

import android.os.Build;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C2354j;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ra.w;
import va.b;
import z30.q;
import za.i0;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lva/m;", "", "", "Lwa/e;", "controllers", "<init>", "(Ljava/util/List;)V", "Lxa/n;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "(Lxa/n;)V", "Lza/i0;", "spec", "Li70/g;", "Lva/b;", "d", "(Lza/i0;)Li70/g;", "workSpec", "", "b", "(Lza/i0;)Z", "a", "Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<wa.e> controllers;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements i70.g<va.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g[] f80385a;

        /* JADX INFO: renamed from: va.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1187a implements z30.a<va.b[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g[] f80386a;

            public C1187a(i70.g[] gVarArr) {
                this.f80386a = gVarArr;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final va.b[] invoke() {
                return new va.b[this.f80386a.length];
            }
        }

        /* JADX INFO: compiled from: Zip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {288}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Li70/h;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        public static final class b extends kotlin.coroutines.jvm.internal.m implements q<i70.h<? super va.b>, va.b[], Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80387a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f80388b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f80389c;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(i70.h<? super va.b> hVar, va.b[] bVarArr, Continuation<? super j0> continuation) {
                b bVar = new b(continuation);
                bVar.f80388b = hVar;
                bVar.f80389c = bVarArr;
                return bVar.invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                va.b bVar;
                Object objF = q30.b.f();
                int i11 = this.f80387a;
                if (i11 == 0) {
                    v.b(obj);
                    i70.h hVar = (i70.h) this.f80388b;
                    va.b[] bVarArr = (va.b[]) ((Object[]) this.f80389c);
                    int length = bVarArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            bVar = null;
                            break;
                        }
                        bVar = bVarArr[i12];
                        if (!s.e(bVar, b.a.f80352a)) {
                            break;
                        }
                        i12++;
                    }
                    if (bVar == null) {
                        bVar = b.a.f80352a;
                    }
                    this.f80387a = 1;
                    if (hVar.emit(bVar, this) == objF) {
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

        public a(i70.g[] gVarArr) {
            this.f80385a = gVarArr;
        }

        @Override // i70.g
        public Object collect(i70.h<? super va.b> hVar, Continuation continuation) {
            i70.g[] gVarArr = this.f80385a;
            Object objA = C2354j.a(hVar, gVarArr, new C1187a(gVarArr), new b(null), continuation);
            return objA == q30.b.f() ? objA : j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(List<? extends wa.e> controllers) {
        s.i(controllers, "controllers");
        this.controllers = controllers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(wa.e it) {
        s.i(it, "it");
        String simpleName = it.getClass().getSimpleName();
        s.h(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final boolean b(i0 workSpec) {
        s.i(workSpec, "workSpec");
        List<wa.e> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((wa.e) obj).b(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            w.e().a(n.f80390a, "Work " + workSpec.id + " constrained by " + u.C0(arrayList, null, null, null, 0, null, new z30.l() { // from class: va.l
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return m.c((wa.e) obj2);
                }
            }, 31, null));
        }
        return arrayList.isEmpty();
    }

    public final i70.g<b> d(i0 spec) {
        s.i(spec, "spec");
        List<wa.e> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((wa.e) obj).c(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((wa.e) it.next()).a(spec.constraints));
        }
        return i70.i.q(new a((i70.g[]) u.k1(arrayList2).toArray(new i70.g[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(xa.n trackers) {
        this((List<? extends wa.e>) u.s(new wa.c(trackers.a()), new wa.d(trackers.getBatteryNotLowTracker()), new wa.j(trackers.e()), new wa.f(trackers.d()), new wa.i(trackers.d()), new wa.h(trackers.d()), new wa.g(trackers.d()), Build.VERSION.SDK_INT >= 28 ? n.a(trackers.getContext()) : null));
        s.i(trackers, "trackers");
    }
}
