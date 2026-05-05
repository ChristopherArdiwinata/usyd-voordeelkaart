package jq;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l1 extends Fragment implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f42597b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1 f42598a = new n1();

    public static l1 a(Activity activity) {
        l1 l1Var;
        WeakHashMap weakHashMap = f42597b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (l1Var = (l1) weakReference.get()) != null) {
            return l1Var;
        }
        try {
            l1 l1Var2 = (l1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (l1Var2 == null || l1Var2.isRemoving()) {
                l1Var2 = new l1();
                activity.getFragmentManager().beginTransaction().add(l1Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(l1Var2));
            return l1Var2;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e11);
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f42598a.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // jq.i
    public final <T extends h> T e(String str, Class<T> cls) {
        return (T) this.f42598a.a(str, cls);
    }

    @Override // jq.i
    public final Activity l() {
        return getActivity();
    }

    @Override // jq.i
    public final void o(String str, @NonNull h hVar) {
        this.f42598a.b(str, hVar);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        this.f42598a.f(i11, i12, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f42598a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f42598a.i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f42598a.e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f42598a.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f42598a.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f42598a.h();
    }
}
