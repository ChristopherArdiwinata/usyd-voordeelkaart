package bz;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: compiled from: enumHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0000*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"", "Lwy/d;", "Lbz/e;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lwy/c;", "Lbz/d;", "a", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: bz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: enumHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class C0177a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f11446b;

        static {
            int[] iArr = new int[wy.d.values().length];
            try {
                iArr[wy.d.HOMEPAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wy.d.PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wy.d.PLP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wy.d.PDP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11445a = iArr;
            int[] iArr2 = new int[wy.c.values().length];
            try {
                iArr2[wy.c.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[wy.c.IOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f11446b = iArr2;
        }
    }

    public static final List<d> a(List<? extends wy.c> list) {
        if (list == null) {
            return u.n();
        }
        List listP0 = u.p0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            int i11 = C0177a.f11446b[((wy.c) it.next()).ordinal()];
            d dVar = i11 != 1 ? i11 != 2 ? null : d.ios : d.f11456android;
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public static final List<e> b(List<? extends wy.d> list) {
        if (list == null) {
            return u.n();
        }
        List listP0 = u.p0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            int i11 = C0177a.f11445a[((wy.d) it.next()).ordinal()];
            e eVar = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? null : e.pdp : e.plp : e.profile : e.homepage;
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }
}
