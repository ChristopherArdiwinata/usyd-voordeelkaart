package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.view.Lifecycle;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: classes3.dex */
final class m0 implements Parcelable {
    public static final Parcelable.Creator<m0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f7124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f7125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f7126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f7127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f7128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f7129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f7130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f7131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f7132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f7133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f7134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f7135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final String f7136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f7137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f7138o;

    /* JADX INFO: compiled from: FragmentState.java */
    class a implements Parcelable.Creator<m0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m0 createFromParcel(Parcel parcel) {
            return new m0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m0[] newArray(int i11) {
            return new m0[i11];
        }
    }

    m0(Fragment fragment) {
        this.f7124a = fragment.getClass().getName();
        this.f7125b = fragment.mWho;
        this.f7126c = fragment.mFromLayout;
        this.f7127d = fragment.mInDynamicContainer;
        this.f7128e = fragment.mFragmentId;
        this.f7129f = fragment.mContainerId;
        this.f7130g = fragment.mTag;
        this.f7131h = fragment.mRetainInstance;
        this.f7132i = fragment.mRemoving;
        this.f7133j = fragment.mDetached;
        this.f7134k = fragment.mHidden;
        this.f7135l = fragment.mMaxState.ordinal();
        this.f7136m = fragment.mTargetWho;
        this.f7137n = fragment.mTargetRequestCode;
        this.f7138o = fragment.mUserVisibleHint;
    }

    @NonNull
    Fragment a(@NonNull y yVar, @NonNull ClassLoader classLoader) {
        Fragment fragmentA = yVar.a(classLoader, this.f7124a);
        fragmentA.mWho = this.f7125b;
        fragmentA.mFromLayout = this.f7126c;
        fragmentA.mInDynamicContainer = this.f7127d;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f7128e;
        fragmentA.mContainerId = this.f7129f;
        fragmentA.mTag = this.f7130g;
        fragmentA.mRetainInstance = this.f7131h;
        fragmentA.mRemoving = this.f7132i;
        fragmentA.mDetached = this.f7133j;
        fragmentA.mHidden = this.f7134k;
        fragmentA.mMaxState = Lifecycle.State.values()[this.f7135l];
        fragmentA.mTargetWho = this.f7136m;
        fragmentA.mTargetRequestCode = this.f7137n;
        fragmentA.mUserVisibleHint = this.f7138o;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f7124a);
        sb2.append(" (");
        sb2.append(this.f7125b);
        sb2.append(")}:");
        if (this.f7126c) {
            sb2.append(" fromLayout");
        }
        if (this.f7127d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f7129f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f7129f));
        }
        String str = this.f7130g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f7130g);
        }
        if (this.f7131h) {
            sb2.append(" retainInstance");
        }
        if (this.f7132i) {
            sb2.append(" removing");
        }
        if (this.f7133j) {
            sb2.append(" detached");
        }
        if (this.f7134k) {
            sb2.append(" hidden");
        }
        if (this.f7136m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f7136m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f7137n);
        }
        if (this.f7138o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f7124a);
        parcel.writeString(this.f7125b);
        parcel.writeInt(this.f7126c ? 1 : 0);
        parcel.writeInt(this.f7127d ? 1 : 0);
        parcel.writeInt(this.f7128e);
        parcel.writeInt(this.f7129f);
        parcel.writeString(this.f7130g);
        parcel.writeInt(this.f7131h ? 1 : 0);
        parcel.writeInt(this.f7132i ? 1 : 0);
        parcel.writeInt(this.f7133j ? 1 : 0);
        parcel.writeInt(this.f7134k ? 1 : 0);
        parcel.writeInt(this.f7135l);
        parcel.writeString(this.f7136m);
        parcel.writeInt(this.f7137n);
        parcel.writeInt(this.f7138o ? 1 : 0);
    }

    m0(Parcel parcel) {
        this.f7124a = parcel.readString();
        this.f7125b = parcel.readString();
        this.f7126c = parcel.readInt() != 0;
        this.f7127d = parcel.readInt() != 0;
        this.f7128e = parcel.readInt();
        this.f7129f = parcel.readInt();
        this.f7130g = parcel.readString();
        this.f7131h = parcel.readInt() != 0;
        this.f7132i = parcel.readInt() != 0;
        this.f7133j = parcel.readInt() != 0;
        this.f7134k = parcel.readInt() != 0;
        this.f7135l = parcel.readInt();
        this.f7136m = parcel.readString();
        this.f7137n = parcel.readInt();
        this.f7138o = parcel.readInt() != 0;
    }
}
