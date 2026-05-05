package xn;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xn.o;

/* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
/* JADX INFO: loaded from: classes3.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<Lifecycle, com.bumptech.glide.k> f87672a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final o.b f87673b;

    /* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
    private final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f87676a;

        b(FragmentManager fragmentManager) {
            this.f87676a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set<com.bumptech.glide.k> set) {
            List<Fragment> listY0 = fragmentManager.y0();
            int size = listY0.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = listY0.get(i11);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.k kVarA = m.this.a(fragment.getLifecycle());
                if (kVarA != null) {
                    set.add(kVarA);
                }
            }
        }

        @Override // xn.p
        @NonNull
        public Set<com.bumptech.glide.k> a() {
            HashSet hashSet = new HashSet();
            b(this.f87676a, hashSet);
            return hashSet;
        }
    }

    m(@NonNull o.b bVar) {
        this.f87673b = bVar;
    }

    com.bumptech.glide.k a(Lifecycle lifecycle) {
        fo.l.b();
        return this.f87672a.get(lifecycle);
    }

    com.bumptech.glide.k b(Context context, com.bumptech.glide.b bVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z11) {
        fo.l.b();
        com.bumptech.glide.k kVarA = a(lifecycle);
        if (kVarA != null) {
            return kVarA;
        }
        k kVar = new k(lifecycle);
        com.bumptech.glide.k kVarA2 = this.f87673b.a(bVar, kVar, new b(fragmentManager), context);
        this.f87672a.put(lifecycle, kVarA2);
        kVar.a(new a(lifecycle));
        if (z11) {
            kVarA2.l();
        }
        return kVarA2;
    }

    /* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
    class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f87674a;

        a(Lifecycle lifecycle) {
            this.f87674a = lifecycle;
        }

        @Override // xn.l
        public void onDestroy() {
            m.this.f87672a.remove(this.f87674a);
        }

        @Override // xn.l
        public void k() {
        }

        @Override // xn.l
        public void l() {
        }
    }
}
