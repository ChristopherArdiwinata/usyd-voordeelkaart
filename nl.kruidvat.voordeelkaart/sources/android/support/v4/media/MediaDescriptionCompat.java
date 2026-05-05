package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.b;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f2472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f2473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f2474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f2475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f2476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f2477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f2478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f2479i;

    static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i11) {
            return new MediaDescriptionCompat[i11];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f2481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f2482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f2483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f2484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f2485f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f2486g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f2487h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f2480a, this.f2481b, this.f2482c, this.f2483d, this.f2484e, this.f2485f, this.f2486g, this.f2487h);
        }

        public b b(CharSequence charSequence) {
            this.f2483d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f2486g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f2484e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f2485f = uri;
            return this;
        }

        public b f(String str) {
            this.f2480a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f2487h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f2482c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f2481b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f2471a = str;
        this.f2472b = charSequence;
        this.f2473c = charSequence2;
        this.f2474d = charSequence3;
        this.f2475e = bitmap;
        this.f2476f = uri;
        this.f2477g = bundle;
        this.f2478h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        bVar.f(android.support.v4.media.a.f(obj));
        bVar.i(android.support.v4.media.a.h(obj));
        bVar.h(android.support.v4.media.a.g(obj));
        bVar.b(android.support.v4.media.a.b(obj));
        bVar.d(android.support.v4.media.a.d(obj));
        bVar.e(android.support.v4.media.a.e(obj));
        Bundle bundleC = android.support.v4.media.a.c(obj);
        if (bundleC != null) {
            MediaSessionCompat.a(bundleC);
            uri = (Uri) bundleC.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleC;
        } else if (!bundleC.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleC.size() != 2) {
            bundleC.remove("android.support.v4.media.description.MEDIA_URI");
            bundleC.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleC;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else {
            bVar.g(android.support.v4.media.b.a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.f2479i = obj;
        return mediaDescriptionCompatA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object e() {
        Object obj = this.f2479i;
        if (obj != null) {
            return obj;
        }
        Object objB = a.C0023a.b();
        a.C0023a.g(objB, this.f2471a);
        a.C0023a.i(objB, this.f2472b);
        a.C0023a.h(objB, this.f2473c);
        a.C0023a.c(objB, this.f2474d);
        a.C0023a.e(objB, this.f2475e);
        a.C0023a.f(objB, this.f2476f);
        a.C0023a.d(objB, this.f2477g);
        b.a.a(objB, this.f2478h);
        Object objA = a.C0023a.a(objB);
        this.f2479i = objA;
        return objA;
    }

    public String toString() {
        return ((Object) this.f2472b) + ", " + ((Object) this.f2473c) + ", " + ((Object) this.f2474d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        android.support.v4.media.a.i(e(), parcel, i11);
    }
}
