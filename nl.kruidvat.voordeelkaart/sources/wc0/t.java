package wc0;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import f70.o0;
import ha0.AccountBannerCarouselComponent;
import i70.b0;
import i70.p0;
import i70.r0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.v;
import na0.m;

/* JADX INFO: compiled from: CarouselDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lwc0/t;", "Landroidx/lifecycle/d1;", "Lna0/m;", "gandalfAccountRepository", "Lna0/j;", "componentsRepository", "<init>", "(Lna0/m;Lna0/j;)V", "Lha0/a;", "component", "Ll30/j0;", "z", "(Lha0/a;)V", "", "cmsItemId", "y", "(Ljava/lang/String;)V", "b", "Lna0/m;", "c", "Lna0/j;", "Li70/b0;", "Lwc0/u;", "d", "Li70/b0;", "_uiState", "Li70/p0;", "e", "Li70/p0;", "A", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final na0.m gandalfAccountRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.j componentsRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<UIState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p0<UIState> uiState;

    /* JADX INFO: compiled from: CarouselDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.carousel.CarouselDetailViewModel$getCarouselDetail$1", f = "CarouselDetailViewModel.kt", l = {32}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83998a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f84000c;

        /* JADX INFO: renamed from: wc0.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CarouselDetailViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1250a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t f84001a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f84002b;

            C1250a(t tVar, String str) {
                this.f84001a = tVar;
                this.f84002b = str;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(m.State state, Continuation<? super j0> continuation) {
                List listY;
                List<GandalfComponent> listC = state.c();
                AccountBannerCarouselComponent accountBannerCarouselComponent = null;
                if (listC != null && (listY = kotlin.collections.u.Y(listC, AccountBannerCarouselComponent.class)) != null) {
                    String str = this.f84002b;
                    Iterator<T> it = listY.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        T next = it.next();
                        if (kotlin.jvm.internal.s.e(((AccountBannerCarouselComponent) next).getUid(), str)) {
                            accountBannerCarouselComponent = next;
                            break;
                        }
                    }
                    accountBannerCarouselComponent = accountBannerCarouselComponent;
                }
                this.f84001a.z(accountBannerCarouselComponent);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84000c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return t.this.new a(this.f84000c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f83998a;
            if (i11 == 0) {
                v.b(obj);
                b0 b0Var = t.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, UIState.b((UIState) value, true, null, null, null, 14, null)));
                p0<m.State> p0VarJ = t.this.gandalfAccountRepository.j();
                C1250a c1250a = new C1250a(t.this, this.f84000c);
                this.f83998a = 1;
                if (p0VarJ.collect(c1250a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CarouselDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.carousel.CarouselDetailViewModel$getFolders$1", f = "CarouselDetailViewModel.kt", l = {45, R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f84003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f84004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f84005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f84006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f84007e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AccountBannerCarouselComponent f84009g;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map f84010a;

            public a(Map map) {
                this.f84010a = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e((Integer) this.f84010a.get(((GandalfPromoBannerComponent) t11).getUid()), (Integer) this.f84010a.get(((GandalfPromoBannerComponent) t12).getUid()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AccountBannerCarouselComponent accountBannerCarouselComponent, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f84009g = accountBannerCarouselComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return t.this.new b(this.f84009g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:58:0x014a, code lost:
        
            if (r0 == r7) goto L59;
         */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0188  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 411
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: wc0.t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public t(na0.m gandalfAccountRepository, na0.j componentsRepository) {
        kotlin.jvm.internal.s.i(gandalfAccountRepository, "gandalfAccountRepository");
        kotlin.jvm.internal.s.i(componentsRepository, "componentsRepository");
        this.gandalfAccountRepository = gandalfAccountRepository;
        this.componentsRepository = componentsRepository;
        b0<UIState> b0VarA = r0.a(new UIState(false, null, null, null, 15, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(AccountBannerCarouselComponent component) {
        f70.k.d(e1.a(this), f70.e1.a(), null, new b(component, null), 2, null);
    }

    public final p0<UIState> A() {
        return this.uiState;
    }

    public final void y(String cmsItemId) {
        kotlin.jvm.internal.s.i(cmsItemId, "cmsItemId");
        f70.k.d(e1.a(this), null, null, new a(cmsItemId, null), 3, null);
    }
}
