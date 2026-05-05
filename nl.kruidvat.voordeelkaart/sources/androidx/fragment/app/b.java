package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.p0;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: BackStackRecordState.java */
/* JADX INFO: loaded from: classes3.dex */
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f7015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f7016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f7017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f7018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f7019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f7020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f7021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f7022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f7023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f7024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f7025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f7026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList<String> f7027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f7028n;

    /* JADX INFO: compiled from: BackStackRecordState.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i11) {
            return new b[i11];
        }
    }

    b(androidx.fragment.app.a aVar) {
        int size = aVar.f7161c.size();
        this.f7015a = new int[size * 6];
        if (!aVar.f7167i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f7016b = new ArrayList<>(size);
        this.f7017c = new int[size];
        this.f7018d = new int[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            p0.a aVar2 = aVar.f7161c.get(i12);
            int i13 = i11 + 1;
            this.f7015a[i11] = aVar2.f7178a;
            ArrayList<String> arrayList = this.f7016b;
            Fragment fragment = aVar2.f7179b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f7015a;
            iArr[i13] = aVar2.f7180c ? 1 : 0;
            iArr[i11 + 2] = aVar2.f7181d;
            iArr[i11 + 3] = aVar2.f7182e;
            int i14 = i11 + 5;
            iArr[i11 + 4] = aVar2.f7183f;
            i11 += 6;
            iArr[i14] = aVar2.f7184g;
            this.f7017c[i12] = aVar2.f7185h.ordinal();
            this.f7018d[i12] = aVar2.f7186i.ordinal();
        }
        this.f7019e = aVar.f7166h;
        this.f7020f = aVar.f7169k;
        this.f7021g = aVar.f7010v;
        this.f7022h = aVar.f7170l;
        this.f7023i = aVar.f7171m;
        this.f7024j = aVar.f7172n;
        this.f7025k = aVar.f7173o;
        this.f7026l = aVar.f7174p;
        this.f7027m = aVar.f7175q;
        this.f7028n = aVar.f7176r;
    }

    private void a(@NonNull androidx.fragment.app.a aVar) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            boolean z11 = true;
            if (i11 >= this.f7015a.length) {
                aVar.f7166h = this.f7019e;
                aVar.f7169k = this.f7020f;
                aVar.f7167i = true;
                aVar.f7170l = this.f7022h;
                aVar.f7171m = this.f7023i;
                aVar.f7172n = this.f7024j;
                aVar.f7173o = this.f7025k;
                aVar.f7174p = this.f7026l;
                aVar.f7175q = this.f7027m;
                aVar.f7176r = this.f7028n;
                return;
            }
            p0.a aVar2 = new p0.a();
            int i13 = i11 + 1;
            aVar2.f7178a = this.f7015a[i11];
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i12 + " base fragment #" + this.f7015a[i13]);
            }
            aVar2.f7185h = Lifecycle.State.values()[this.f7017c[i12]];
            aVar2.f7186i = Lifecycle.State.values()[this.f7018d[i12]];
            int[] iArr = this.f7015a;
            int i14 = i11 + 2;
            if (iArr[i13] == 0) {
                z11 = false;
            }
            aVar2.f7180c = z11;
            int i15 = iArr[i14];
            aVar2.f7181d = i15;
            int i16 = iArr[i11 + 3];
            aVar2.f7182e = i16;
            int i17 = i11 + 5;
            int i18 = iArr[i11 + 4];
            aVar2.f7183f = i18;
            i11 += 6;
            int i19 = iArr[i17];
            aVar2.f7184g = i19;
            aVar.f7162d = i15;
            aVar.f7163e = i16;
            aVar.f7164f = i18;
            aVar.f7165g = i19;
            aVar.e(aVar2);
            i12++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public androidx.fragment.app.a e(@NonNull FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f7010v = this.f7021g;
        for (int i11 = 0; i11 < this.f7016b.size(); i11++) {
            String str = this.f7016b.get(i11);
            if (str != null) {
                aVar.f7161c.get(i11).f7179b = fragmentManager.i0(str);
            }
        }
        aVar.u(1);
        return aVar;
    }

    @NonNull
    public androidx.fragment.app.a f(@NonNull FragmentManager fragmentManager, @NonNull Map<String, Fragment> map) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        for (int i11 = 0; i11 < this.f7016b.size(); i11++) {
            String str = this.f7016b.get(i11);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f7020f + " failed due to missing saved state for Fragment (" + str + ")");
                }
                aVar.f7161c.get(i11).f7179b = fragment;
            }
        }
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeIntArray(this.f7015a);
        parcel.writeStringList(this.f7016b);
        parcel.writeIntArray(this.f7017c);
        parcel.writeIntArray(this.f7018d);
        parcel.writeInt(this.f7019e);
        parcel.writeString(this.f7020f);
        parcel.writeInt(this.f7021g);
        parcel.writeInt(this.f7022h);
        TextUtils.writeToParcel(this.f7023i, parcel, 0);
        parcel.writeInt(this.f7024j);
        TextUtils.writeToParcel(this.f7025k, parcel, 0);
        parcel.writeStringList(this.f7026l);
        parcel.writeStringList(this.f7027m);
        parcel.writeInt(this.f7028n ? 1 : 0);
    }

    b(Parcel parcel) {
        this.f7015a = parcel.createIntArray();
        this.f7016b = parcel.createStringArrayList();
        this.f7017c = parcel.createIntArray();
        this.f7018d = parcel.createIntArray();
        this.f7019e = parcel.readInt();
        this.f7020f = parcel.readString();
        this.f7021g = parcel.readInt();
        this.f7022h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f7023i = (CharSequence) creator.createFromParcel(parcel);
        this.f7024j = parcel.readInt();
        this.f7025k = (CharSequence) creator.createFromParcel(parcel);
        this.f7026l = parcel.createStringArrayList();
        this.f7027m = parcel.createStringArrayList();
        this.f7028n = parcel.readInt() != 0;
    }
}
