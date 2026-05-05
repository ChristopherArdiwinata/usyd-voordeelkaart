package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f8622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f8623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8629k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new f2.a(), new f2.a(), new f2.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f8623e.writeInt(-1);
        } else {
            this.f8623e.writeInt(bArr.length);
            this.f8623e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f8623e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i11) {
        this.f8623e.writeInt(i11);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f8623e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f8623e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i11 = this.f8627i;
        if (i11 >= 0) {
            int i12 = this.f8622d.get(i11);
            int iDataPosition = this.f8623e.dataPosition();
            this.f8623e.setDataPosition(i12);
            this.f8623e.writeInt(iDataPosition - i12);
            this.f8623e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f8623e;
        int iDataPosition = parcel.dataPosition();
        int i11 = this.f8628j;
        if (i11 == this.f8624f) {
            i11 = this.f8625g;
        }
        return new a(parcel, iDataPosition, i11, this.f8626h + "  ", this.f8619a, this.f8620b, this.f8621c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f8623e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i11 = this.f8623e.readInt();
        if (i11 < 0) {
            return null;
        }
        byte[] bArr = new byte[i11];
        this.f8623e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f8623e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i11) {
        while (this.f8628j < this.f8625g) {
            int i12 = this.f8629k;
            if (i12 == i11) {
                return true;
            }
            if (String.valueOf(i12).compareTo(String.valueOf(i11)) > 0) {
                return false;
            }
            this.f8623e.setDataPosition(this.f8628j);
            int i13 = this.f8623e.readInt();
            this.f8629k = this.f8623e.readInt();
            this.f8628j += i13;
        }
        return this.f8629k == i11;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f8623e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return (T) this.f8623e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f8623e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i11) {
        a();
        this.f8627i = i11;
        this.f8622d.put(i11, this.f8623e.dataPosition());
        E(0);
        E(i11);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z11) {
        this.f8623e.writeInt(z11 ? 1 : 0);
    }

    private a(Parcel parcel, int i11, int i12, String str, f2.a<String, Method> aVar, f2.a<String, Method> aVar2, f2.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f8622d = new SparseIntArray();
        this.f8627i = -1;
        this.f8629k = -1;
        this.f8623e = parcel;
        this.f8624f = i11;
        this.f8625g = i12;
        this.f8628j = i11;
        this.f8626h = str;
    }
}
