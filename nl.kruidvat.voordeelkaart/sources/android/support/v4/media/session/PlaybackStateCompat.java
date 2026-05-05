package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.g;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f2513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f2514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f2515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f2516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f2517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f2518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f2519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f2520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f2521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f2522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f2523k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f2524l;

    static class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i11) {
            return new PlaybackStateCompat[i11];
        }
    }

    PlaybackStateCompat(int i11, long j11, long j12, float f11, long j13, int i12, CharSequence charSequence, long j14, List<CustomAction> list, long j15, Bundle bundle) {
        this.f2513a = i11;
        this.f2514b = j11;
        this.f2515c = j12;
        this.f2516d = f11;
        this.f2517e = j13;
        this.f2518f = i12;
        this.f2519g = charSequence;
        this.f2520h = j14;
        this.f2521i = new ArrayList(list);
        this.f2522j = j15;
        this.f2523k = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        List<Object> listD = g.d(obj);
        if (listD != null) {
            arrayList = new ArrayList(listD.size());
            Iterator<Object> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.a(it.next()));
            }
        }
        Bundle bundleA = h.a(obj);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(g.i(obj), g.h(obj), g.c(obj), g.g(obj), g.a(obj), 0, g.e(obj), g.f(obj), arrayList, g.b(obj), bundleA);
        playbackStateCompat.f2524l = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f2513a + ", position=" + this.f2514b + ", buffered position=" + this.f2515c + ", speed=" + this.f2516d + ", updated=" + this.f2520h + ", actions=" + this.f2517e + ", error code=" + this.f2518f + ", error message=" + this.f2519g + ", custom actions=" + this.f2521i + ", active item id=" + this.f2522j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2513a);
        parcel.writeLong(this.f2514b);
        parcel.writeFloat(this.f2516d);
        parcel.writeLong(this.f2520h);
        parcel.writeLong(this.f2515c);
        parcel.writeLong(this.f2517e);
        TextUtils.writeToParcel(this.f2519g, parcel, i11);
        parcel.writeTypedList(this.f2521i);
        parcel.writeLong(this.f2522j);
        parcel.writeBundle(this.f2523k);
        parcel.writeInt(this.f2518f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f2526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f2528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f2529e;

        static class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i11) {
                return new CustomAction[i11];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i11, Bundle bundle) {
            this.f2525a = str;
            this.f2526b = charSequence;
            this.f2527c = i11;
            this.f2528d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
            customAction.f2529e = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f2526b) + ", mIcon=" + this.f2527c + ", mExtras=" + this.f2528d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f2525a);
            TextUtils.writeToParcel(this.f2526b, parcel, i11);
            parcel.writeInt(this.f2527c);
            parcel.writeBundle(this.f2528d);
        }

        CustomAction(Parcel parcel) {
            this.f2525a = parcel.readString();
            this.f2526b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2527c = parcel.readInt();
            this.f2528d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f2513a = parcel.readInt();
        this.f2514b = parcel.readLong();
        this.f2516d = parcel.readFloat();
        this.f2520h = parcel.readLong();
        this.f2515c = parcel.readLong();
        this.f2517e = parcel.readLong();
        this.f2519g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2521i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f2522j = parcel.readLong();
        this.f2523k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f2518f = parcel.readInt();
    }
}
