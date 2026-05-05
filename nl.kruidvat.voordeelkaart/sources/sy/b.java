package sy;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.InterfaceC1403j;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.l0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import na.a;
import sy.b;
import z30.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lsy/b;", "Lna/a;", "T", "Lc40/c;", "Landroidx/fragment/app/Fragment;", "fragment", "Lkotlin/Function1;", "Landroid/view/View;", "viewBindingFactory", "<init>", "(Landroidx/fragment/app/Fragment;Lz30/l;)V", "thisRef", "Lg40/l;", "property", "getValue", "(Landroidx/fragment/app/Fragment;Lg40/l;)Lna/a;", "binding", "Lna/a;", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "Lz30/l;", "getViewBindingFactory", "()Lz30/l;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b<T extends na.a> implements c40.c<Fragment, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f69970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<View, T> f69971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f69972c;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"sy/b$a", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ll30/j0;", "f", "(Landroidx/lifecycle/LifecycleOwner;)V", "onDestroy", "Landroidx/lifecycle/l0;", "viewLifecycleOwnerLiveDataObserver", "Landroidx/lifecycle/l0;", "getViewLifecycleOwnerLiveDataObserver", "()Landroidx/lifecycle/l0;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC1403j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0<LifecycleOwner> f69973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b<T> f69974b;

        /* JADX INFO: renamed from: sy.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"sy/b$a$a", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ll30/j0;", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1070a implements InterfaceC1403j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b<T> f69975a;

            public C1070a(b<T> bVar) {
                this.f69975a = bVar;
            }

            @Override // androidx.view.InterfaceC1403j
            public void onDestroy(LifecycleOwner owner) {
                s.i(owner, "owner");
                this.f69975a.f69972c = null;
            }
        }

        public a(final b<T> bVar) {
            this.f69974b = bVar;
            this.f69973a = new l0() { // from class: sy.a
                @Override // androidx.view.l0
                public final void a(Object obj) {
                    b.a.a(bVar, (LifecycleOwner) obj);
                }
            };
        }

        public static final void a(b this$0, LifecycleOwner lifecycleOwner) {
            s.i(this$0, "this$0");
            if (lifecycleOwner == null) {
                return;
            }
            lifecycleOwner.getLifecycle().a(new C1070a(this$0));
        }

        @Override // androidx.view.InterfaceC1403j
        public void f(LifecycleOwner owner) {
            s.i(owner, "owner");
            this.f69974b.f69970a.getViewLifecycleOwnerLiveData().i(this.f69973a);
        }

        @Override // androidx.view.InterfaceC1403j
        public void onDestroy(LifecycleOwner owner) {
            s.i(owner, "owner");
            this.f69974b.f69970a.getViewLifecycleOwnerLiveData().m(this.f69973a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(Fragment fragment, l<? super View, ? extends T> viewBindingFactory) {
        s.i(fragment, "fragment");
        s.i(viewBindingFactory, "viewBindingFactory");
        this.f69970a = fragment;
        this.f69971b = viewBindingFactory;
        fragment.getLifecycle().a(new a(this));
    }

    @Override // c40.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T getValue(Fragment thisRef, g40.l<?> property) {
        s.i(thisRef, "thisRef");
        s.i(property, "property");
        T t11 = this.f69972c;
        if (t11 != null) {
            return t11;
        }
        Lifecycle lifecycle = this.f69970a.getViewLifecycleOwner().getLifecycle();
        s.h(lifecycle, "fragment.viewLifecycleOwner.lifecycle");
        if (!lifecycle.getState().b(Lifecycle.State.INITIALIZED)) {
            throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
        }
        l<View, T> lVar = this.f69971b;
        View viewRequireView = thisRef.requireView();
        s.h(viewRequireView, "thisRef.requireView()");
        T tInvoke = lVar.invoke(viewRequireView);
        this.f69972c = tInvoke;
        return tInvoke;
    }
}
