package jq;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o1 extends Fragment implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f42630b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1 f42631a = new n1();

    public static o1 t(androidx.fragment.app.u uVar) {
        o1 o1Var;
        FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
        WeakHashMap weakHashMap = f42630b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(uVar);
        if (weakReference != null && (o1Var = (o1) weakReference.get()) != null) {
            return o1Var;
        }
        try {
            o1 o1Var2 = (o1) supportFragmentManager.findFragmentByTag("SLifecycleFragmentImpl");
            if (o1Var2 == null || o1Var2.isRemoving()) {
                o1Var2 = new o1();
                supportFragmentManager.q().d(o1Var2, "SLifecycleFragmentImpl").i();
            }
            weakHashMap.put(uVar, new WeakReference(o1Var2));
            return o1Var2;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f42631a.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // jq.i
    public final <T extends h> T e(String str, Class<T> cls) {
        return (T) this.f42631a.a(str, cls);
    }

    @Override // jq.i
    public final Activity l() {
        return getActivity();
    }

    @Override // jq.i
    public final void o(String str, @NonNull h hVar) {
        this.f42631a.b(str, hVar);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        this.f42631a.f(i11, i12, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f42631a.c(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f42631a.i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f42631a.e();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f42631a.g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f42631a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f42631a.h();
    }
}
