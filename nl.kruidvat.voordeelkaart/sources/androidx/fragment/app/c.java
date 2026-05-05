package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BackStackState.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<String> f7033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<b> f7034b;

    /* JADX INFO: compiled from: BackStackState.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i11) {
            return new c[i11];
        }
    }

    c(List<String> list, List<b> list2) {
        this.f7033a = list;
        this.f7034b = list2;
    }

    @NonNull
    List<androidx.fragment.app.a> a(@NonNull FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.f7033a.size());
        for (String str : this.f7033a) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleB = fragmentManager.x0().B(str, null);
                if (bundleB != null) {
                    ClassLoader classLoader = fragmentManager.z0().getContext().getClassLoader();
                    Fragment fragmentA = ((m0) bundleB.getParcelable("state")).a(fragmentManager.w0(), classLoader);
                    fragmentA.mSavedFragmentState = bundleB;
                    if (bundleB.getBundle("savedInstanceState") == null) {
                        fragmentA.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleB.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentA.setArguments(bundle);
                    map2.put(fragmentA.mWho, fragmentA);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = this.f7034b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeStringList(this.f7033a);
        parcel.writeTypedList(this.f7034b);
    }

    c(@NonNull Parcel parcel) {
        this.f7033a = parcel.createStringArrayList();
        this.f7034b = parcel.createTypedArrayList(b.CREATOR);
    }
}
