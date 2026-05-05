package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.k0;
import androidx.view.l0;
import f2.m1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends LoaderManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f7797c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LifecycleOwner f7798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final b f7799b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class b extends d1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ViewModelProvider.Factory f7803d = new C0103a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private m1<C0102a> f7804b = new m1<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7805c = false;

        /* JADX INFO: renamed from: androidx.loader.app.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class C0103a implements ViewModelProvider.Factory {
            C0103a() {
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            @NonNull
            public <T extends d1> T c(@NonNull Class<T> cls) {
                return new b();
            }
        }

        b() {
        }

        @NonNull
        static b u(ViewModelStore viewModelStore) {
            return (b) new ViewModelProvider(viewModelStore, f7803d).b(b.class);
        }

        @Override // androidx.view.d1
        protected void s() {
            super.s();
            int iQ = this.f7804b.q();
            for (int i11 = 0; i11 < iQ; i11++) {
                this.f7804b.r(i11).o(true);
            }
            this.f7804b.b();
        }

        public void t(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f7804b.q() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i11 = 0; i11 < this.f7804b.q(); i11++) {
                    C0102a c0102aR = this.f7804b.r(i11);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f7804b.m(i11));
                    printWriter.print(": ");
                    printWriter.println(c0102aR.toString());
                    c0102aR.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void v() {
            int iQ = this.f7804b.q();
            for (int i11 = 0; i11 < iQ; i11++) {
                this.f7804b.r(i11).q();
            }
        }
    }

    a(@NonNull LifecycleOwner lifecycleOwner, @NonNull ViewModelStore viewModelStore) {
        this.f7798a = lifecycleOwner;
        this.f7799b = b.u(viewModelStore);
    }

    @Override // androidx.loader.app.LoaderManager
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f7799b.t(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.LoaderManager
    public void c() {
        this.f7799b.v();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        n7.a.a(this.f7798a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class C0102a<D> extends k0<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f7800l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f7801m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private LifecycleOwner f7802n;

        @Override // androidx.view.AbstractC1396f0
        protected void j() {
            if (a.f7797c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.view.AbstractC1396f0
        protected void k() {
            if (a.f7797c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.AbstractC1396f0
        public void m(@NonNull l0<? super D> l0Var) {
            super.m(l0Var);
            this.f7802n = null;
        }

        @Override // androidx.view.k0, androidx.view.AbstractC1396f0
        public void n(D d11) {
            super.n(d11);
        }

        b9.a<D> o(boolean z11) {
            if (a.f7797c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f7800l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f7801m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("  ");
            throw null;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f7800l);
            sb2.append(" : ");
            n7.a.a(null, sb2);
            sb2.append("}}");
            return sb2.toString();
        }

        void q() {
        }
    }
}
