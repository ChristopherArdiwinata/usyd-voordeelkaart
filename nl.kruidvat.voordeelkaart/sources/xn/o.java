package xn;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import com.bumptech.glide.load.resource.bitmap.x;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: classes3.dex */
public class o implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f87678f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.k f87679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f87680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2.a<View, Fragment> f87681c = new f2.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f87682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f87683e;

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    class a implements b {
        a() {
        }

        @Override // xn.o.b
        @NonNull
        public com.bumptech.glide.k a(@NonNull com.bumptech.glide.b bVar, @NonNull j jVar, @NonNull p pVar, @NonNull Context context) {
            return new com.bumptech.glide.k(bVar, jVar, pVar, context);
        }
    }

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    public interface b {
        @NonNull
        com.bumptech.glide.k a(@NonNull com.bumptech.glide.b bVar, @NonNull j jVar, @NonNull p pVar, @NonNull Context context);
    }

    public o(b bVar) {
        bVar = bVar == null ? f87678f : bVar;
        this.f87680b = bVar;
        this.f87683e = new m(bVar);
        this.f87682d = b();
    }

    private static void a(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (x.f14375f && x.f14374e) ? new h() : new f();
    }

    private static Activity c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static void d(Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager().y0(), map);
            }
        }
    }

    private Fragment e(@NonNull View view, @NonNull u uVar) {
        this.f87681c.clear();
        d(uVar.getSupportFragmentManager().y0(), this.f87681c);
        View viewFindViewById = uVar.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f87681c.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f87681c.clear();
        return fragment;
    }

    @NonNull
    private com.bumptech.glide.k j(@NonNull Context context) {
        if (this.f87679a == null) {
            synchronized (this) {
                try {
                    if (this.f87679a == null) {
                        this.f87679a = this.f87680b.a(com.bumptech.glide.b.c(context.getApplicationContext()), new xn.a(), new g(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f87679a;
    }

    private static boolean k(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    @NonNull
    public com.bumptech.glide.k f(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (fo.l.t() && !(context instanceof Application)) {
            if (context instanceof u) {
                return i((u) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    @NonNull
    public com.bumptech.glide.k g(@NonNull View view) {
        if (fo.l.s()) {
            return f(view.getContext().getApplicationContext());
        }
        fo.k.e(view);
        fo.k.f(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return f(view.getContext().getApplicationContext());
        }
        if (!(activityC instanceof u)) {
            return f(view.getContext().getApplicationContext());
        }
        u uVar = (u) activityC;
        Fragment fragmentE = e(view, uVar);
        return fragmentE != null ? h(fragmentE) : i(uVar);
    }

    @NonNull
    public com.bumptech.glide.k h(@NonNull Fragment fragment) {
        fo.k.f(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (fo.l.s()) {
            return f(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f87682d.a(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f87683e.b(context, com.bumptech.glide.b.c(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }

    @NonNull
    public com.bumptech.glide.k i(@NonNull u uVar) {
        if (fo.l.s()) {
            return f(uVar.getApplicationContext());
        }
        a(uVar);
        this.f87682d.a(uVar);
        boolean zK = k(uVar);
        return this.f87683e.b(uVar, com.bumptech.glide.b.c(uVar.getApplicationContext()), uVar.getLifecycle(), uVar.getSupportFragmentManager(), zK);
    }
}
