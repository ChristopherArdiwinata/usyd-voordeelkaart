package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class yd extends a8 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f16929i = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f16930j = {"_err"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f16931k = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SecureRandom f16932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicLong f16933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r9.a f16935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f16936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f16937h;

    yd(w6 w6Var) {
        super(w6Var);
        this.f16937h = null;
        this.f16933d = new AtomicLong(0L);
    }

    static MessageDigest C() {
        MessageDigest messageDigest;
        for (int i11 = 0; i11 < 2; i11++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    static long D(byte[] bArr) {
        kq.q.l(bArr);
        int length = bArr.length;
        int i11 = 0;
        kq.q.p(length > 0);
        long j11 = 0;
        for (int i12 = length - 1; i12 >= 0 && i12 >= bArr.length - 8; i12--) {
            j11 += (((long) bArr[i12]) & 255) << i11;
            i11 += 8;
        }
        return j11;
    }

    static boolean E(Context context, boolean z11) {
        kq.q.l(context);
        return F(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    static boolean F(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    private static boolean O(String str, String[] strArr) {
        kq.q.l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean U(String str) {
        return !f16930j[0].equals(str);
    }

    public static ArrayList h0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", iVar.f16258a);
            bundle.putString("origin", iVar.f16259b);
            bundle.putLong("creation_timestamp", iVar.f16261d);
            bundle.putString("name", iVar.f16260c.f16725b);
            mr.p.a(bundle, kq.q.l(iVar.f16260c.f()));
            bundle.putBoolean("active", iVar.f16262e);
            String str = iVar.f16263f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            g0 g0Var = iVar.f16264g;
            if (g0Var != null) {
                bundle.putString("timed_out_event_name", g0Var.f16198a);
                e0 e0Var = g0Var.f16199b;
                if (e0Var != null) {
                    bundle.putBundle("timed_out_event_params", e0Var.A());
                }
            }
            bundle.putLong("trigger_timeout", iVar.f16265h);
            g0 g0Var2 = iVar.f16266i;
            if (g0Var2 != null) {
                bundle.putString("triggered_event_name", g0Var2.f16198a);
                e0 e0Var2 = g0Var2.f16199b;
                if (e0Var2 != null) {
                    bundle.putBundle("triggered_event_params", e0Var2.A());
                }
            }
            bundle.putLong("triggered_timestamp", iVar.f16260c.f16726c);
            bundle.putLong("time_to_live", iVar.f16267j);
            g0 g0Var3 = iVar.f16268k;
            if (g0Var3 != null) {
                bundle.putString("expired_event_name", g0Var3.f16198a);
                e0 e0Var3 = g0Var3.f16199b;
                if (e0Var3 != null) {
                    bundle.putBundle("expired_event_params", e0Var3.A());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static boolean j0(Context context) {
        ActivityInfo receiverInfo;
        kq.q.l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void k0(da daVar, Bundle bundle, boolean z11) {
        if (bundle != null && daVar != null) {
            if (!bundle.containsKey("_sc") || z11) {
                String str = daVar.f16094a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = daVar.f16095b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", daVar.f16096c);
                return;
            }
            z11 = false;
        }
        if (bundle != null && daVar == null && z11) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    static final boolean m0(Bundle bundle, int i11) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i11);
        return true;
    }

    private final Object n0(int i11, Object obj, boolean z11, boolean z12, String str) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return q(obj.toString(), i11, z11);
        }
        if (!z12 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleQ = Q((Bundle) parcelable, null);
                if (!bundleQ.isEmpty()) {
                    arrayList.add(bundleQ);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final int o0(String str) {
        if ("_ldl".equals(str)) {
            this.f16952a.w();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f16952a.w();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f16952a.w();
            return 100;
        }
        this.f16952a.w();
        return 36;
    }

    static boolean r0(String str) {
        kq.q.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    final void A(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            w6 w6Var = this.f16952a;
            w6Var.a().t().c("Not putting event parameter. Invalid value type. name, type", w6Var.D().b(str), simpleName);
        }
    }

    final int A0(String str) {
        if (!u0("event param", str)) {
            return 3;
        }
        if (!v0("event param", null, null, str)) {
            return 14;
        }
        this.f16952a.w();
        return !w0("event param", 40, str) ? 3 : 0;
    }

    final void B(xd xdVar, String str, int i11, String str2, String str3, int i12) {
        Bundle bundle = new Bundle();
        m0(bundle, i11);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i11 == 6 || i11 == 7 || i11 == 2) {
            bundle.putLong("_el", i12);
        }
        xdVar.a(str, "_err", bundle);
    }

    final boolean B0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean C0(String str, String str2, int i11, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i11) {
                this.f16952a.a().t().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    final void D0(String str, String str2, String str3, Bundle bundle, List list, boolean z11) {
        int iZ0;
        String str4;
        int iR;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        w6 w6Var = this.f16952a;
        int i11 = true != w6Var.w().f16952a.C().V(231100000, true) ? 0 : 35;
        int i12 = 0;
        boolean z12 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str5)) {
                iZ0 = !z11 ? z0(str5) : 0;
                if (iZ0 == 0) {
                    iZ0 = A0(str5);
                }
            } else {
                iZ0 = 0;
            }
            if (iZ0 != 0) {
                x(bundle, iZ0, str5, iZ0 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (B0(bundle.get(str5))) {
                    w6Var.a().t().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    iR = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    iR = r(str, str2, str5, bundle.get(str5), bundle, list2, z11, false);
                }
                if (iR != 0 && !"_ev".equals(str5)) {
                    x(bundle, iR, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (r0(str5) && !O(str5, mr.t.f50016d)) {
                    i12++;
                    if (!V(231100000, true)) {
                        w6Var.a().q().c("Item array not supported on client's version of Google Play Services (Android Only)", w6Var.D().a(str2), w6Var.D().e(bundle));
                        m0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i12 > i11) {
                        if (!w6Var.w().H(str4, c5.f15992f1) || !z12) {
                            n5 n5VarQ = w6Var.a().q();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 55);
                            sb2.append("Item can't contain more than ");
                            sb2.append(i11);
                            sb2.append(" item-scoped custom params");
                            n5VarQ.c(sb2.toString(), w6Var.D().a(str2), w6Var.D().e(bundle));
                        }
                        m0(bundle, 28);
                        bundle.remove(str5);
                        list2 = list;
                        z12 = true;
                    }
                }
            }
            list2 = list;
        }
    }

    final boolean G() {
        h();
        return J() == 1;
    }

    final r9.a H() {
        if (this.f16935f == null) {
            this.f16935f = r9.a.a(this.f16952a.d());
        }
        return this.f16935f;
    }

    final int I() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    final long J() {
        long j11;
        h();
        if (!L(this.f16952a.L().q())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j11 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j11 = 8;
        } else {
            w6 w6Var = this.f16952a;
            int I = I();
            w6Var.w();
            j11 = I < ((Integer) c5.f16012m0.b(null)).intValue() ? 16L : 0L;
        }
        if (!M("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j11 |= 2;
        }
        if (j11 == 0 && !K()) {
            j11 = 64;
        }
        if (j11 == 0) {
            return 1L;
        }
        return j11;
    }

    final boolean K() {
        Object e11;
        Integer num;
        if (this.f16936g == null) {
            r9.a aVarH = H();
            boolean z11 = false;
            if (aVarH == null) {
                return false;
            }
            try {
                num = aVarH.b().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z11 = true;
                        }
                    } catch (InterruptedException e12) {
                        e11 = e12;
                        this.f16952a.a().r().b("Measurement manager api exception", e11);
                        this.f16936g = Boolean.FALSE;
                    } catch (CancellationException e13) {
                        e11 = e13;
                        this.f16952a.a().r().b("Measurement manager api exception", e11);
                        this.f16936g = Boolean.FALSE;
                    } catch (ExecutionException e14) {
                        e11 = e14;
                        this.f16952a.a().r().b("Measurement manager api exception", e11);
                        this.f16936g = Boolean.FALSE;
                    } catch (TimeoutException e15) {
                        e11 = e15;
                        this.f16952a.a().r().b("Measurement manager api exception", e11);
                        this.f16936g = Boolean.FALSE;
                    }
                }
                this.f16936g = Boolean.valueOf(z11);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e16) {
                e11 = e16;
                num = null;
            }
            this.f16952a.a().w().b("Measurement manager api status result", num);
        }
        return this.f16936g.booleanValue();
    }

    final boolean L(String str) {
        String str2 = (String) c5.f16024s0.b(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    final boolean M(String str) {
        h();
        w6 w6Var = this.f16952a;
        if (rq.d.a(w6Var.d()).a(str) == 0) {
            return true;
        }
        w6Var.a().v().b("Permission not granted", str);
        return false;
    }

    final boolean P(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        w6 w6Var = this.f16952a;
        String strI = w6Var.w().i();
        w6Var.c();
        return strI.equals(str);
    }

    final Bundle Q(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objS = s(str2, bundle.get(str2));
                if (objS == null) {
                    w6 w6Var = this.f16952a;
                    w6Var.a().t().b("Param value can't be null", w6Var.D().b(str2));
                } else {
                    A(bundle2, str2, objS);
                }
            }
        }
        return bundle2;
    }

    final g0 R(String str, String str2, Bundle bundle, String str3, long j11, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (x0(str2) != 0) {
            w6 w6Var = this.f16952a;
            w6Var.a().o().b("Invalid conditional property event name", w6Var.D().c(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleT = t(str, str2, bundle2, com.google.android.gms.common.util.f.a("_o"), true);
        if (z11) {
            bundleT = Q(bundleT, str);
        }
        kq.q.l(bundleT);
        return new g0(str2, new e0(bundleT), str3, j11);
    }

    final boolean S(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoE = rq.d.a(context).e(str, 64);
            if (packageInfoE == null || (signatureArr = packageInfoE.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e11) {
            this.f16952a.a().o().b("Package name not found", e11);
            return true;
        } catch (CertificateException e12) {
            this.f16952a.a().o().b("Error obtaining certificate", e12);
            return true;
        }
    }

    final byte[] T(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public final boolean V(int i11, boolean z11) {
        Boolean boolX = this.f16952a.J().x();
        if (W() < i11 / 1000) {
            return (boolX == null || boolX.booleanValue()) ? false : true;
        }
        return true;
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int W() {
        if (this.f16937h == null) {
            this.f16937h = Integer.valueOf(com.google.android.gms.common.b.f().a(this.f16952a.d()) / 1000);
        }
        return this.f16937h.intValue();
    }

    public final int X(int i11) {
        return com.google.android.gms.common.b.f().h(this.f16952a.d(), 12451000);
    }

    public final long Y(long j11, long j12) {
        return (j11 + (j12 * 60000)) / 86400000;
    }

    final void Z(Bundle bundle, long j11) {
        long j12 = bundle.getLong("_et");
        if (j12 != 0) {
            this.f16952a.a().r().b("Params already contained engagement", Long.valueOf(j12));
        } else {
            j12 = 0;
        }
        bundle.putLong("_et", j11 + j12);
    }

    public final void a0(com.google.android.gms.internal.measurement.w1 w1Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning string value to wrapper", e11);
        }
    }

    public final void b0(com.google.android.gms.internal.measurement.w1 w1Var, long j11) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j11);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning long value to wrapper", e11);
        }
    }

    public final void c0(com.google.android.gms.internal.measurement.w1 w1Var, int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i11);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning int value to wrapper", e11);
        }
    }

    public final void d0(com.google.android.gms.internal.measurement.w1 w1Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning byte array to wrapper", e11);
        }
    }

    public final void e0(com.google.android.gms.internal.measurement.w1 w1Var, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z11);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning boolean value to wrapper", e11);
        }
    }

    public final void f0(com.google.android.gms.internal.measurement.w1 w1Var, Bundle bundle) {
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning bundle value to wrapper", e11);
        }
    }

    public final void g0(com.google.android.gms.internal.measurement.w1 w1Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f16952a.a().r().b("Error returning bundle list to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.measurement.internal.a8
    protected final boolean i() {
        return true;
    }

    public final URL i0(long j11, String str, String str2, long j12, String str3) {
        try {
            kq.q.f(str2);
            kq.q.f(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 133005L, Integer.valueOf(W())), str2, str, Long.valueOf(j12));
            if (str.equals(this.f16952a.w().j())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e11) {
            e = e11;
            this.f16952a.a().o().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e12) {
            e = e12;
            this.f16952a.a().o().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.a8
    protected final void j() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f16952a.a().r().a("Utils falling back to Random for random id");
            }
        }
        this.f16933d.set(jNextLong);
    }

    final String l0() {
        byte[] bArr = new byte[16];
        q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f16952a.a().q().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        kq.q.l(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        this.f16952a.a().q().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", p5.x(str));
        return false;
    }

    final boolean p(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            kq.q.l(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final long p0() {
        long andIncrement;
        long j11;
        AtomicLong atomicLong = this.f16933d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f16933d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ this.f16952a.e().a()).nextLong();
            int i11 = this.f16934e + 1;
            this.f16934e = i11;
            j11 = jNextLong + ((long) i11);
        }
        return j11;
    }

    public final String q(String str, int i11, boolean z11) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i11) {
            return str;
        }
        if (z11) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i11))).concat("...");
        }
        return null;
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom q0() {
        h();
        if (this.f16932c == null) {
            this.f16932c = new SecureRandom();
        }
        return this.f16932c;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int r(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, android.os.Bundle r17, java.util.List r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.yd.r(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    final Object s(String str, Object obj) {
        if ("_ev".equals(str)) {
            return n0(this.f16952a.w().y(null, false), obj, true, true, null);
        }
        return n0(N(str) ? this.f16952a.w().y(null, false) : this.f16952a.w().x(null, false), obj, false, true, null);
    }

    final Bundle s0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String str;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(queryParameter)) {
                str = "sfmc_id";
            } else {
                str = "sfmc_id";
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(Constants.MEDIUM, queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString(str, queryParameter9);
            }
            for (String str2 : uri.getQueryParameterNames()) {
                if (str2.startsWith("gad_")) {
                    String queryParameter19 = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter19)) {
                        bundle.putString(str2, queryParameter19);
                    }
                }
            }
            return bundle;
        } catch (UnsupportedOperationException e11) {
            this.f16952a.a().r().b("Install referrer url isn't a hierarchical URI", e11);
            return null;
        }
    }

    final Bundle t(String str, String str2, Bundle bundle, List list, boolean z11) {
        int iZ0;
        List list2 = list;
        boolean zO = O(str2, mr.s.f50012d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        w6 w6Var = this.f16952a;
        int iV = w6Var.w().v();
        int i11 = 0;
        boolean z12 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str3)) {
                iZ0 = !z11 ? z0(str3) : 0;
                if (iZ0 == 0) {
                    iZ0 = A0(str3);
                }
            } else {
                iZ0 = 0;
            }
            if (iZ0 != 0) {
                x(bundle2, iZ0, str3, iZ0 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iR = r(str, str2, str3, bundle.get(str3), bundle2, list2, z11, zO);
                if (iR == 17) {
                    x(bundle2, 17, str3, Boolean.FALSE);
                } else if (iR != 0 && !"_ev".equals(str3)) {
                    x(bundle2, iR, iR == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (r0(str3) && (i11 = i11 + 1) > iV) {
                    if (!w6Var.w().H(null, c5.f15992f1) || !z12) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iV).length() + 37);
                        sb2.append("Event can't contain more than ");
                        sb2.append(iV);
                        sb2.append(" params");
                        w6Var.a().q().c(sb2.toString(), w6Var.D().a(str2), w6Var.D().e(bundle));
                    }
                    m0(bundle2, 5);
                    bundle2.remove(str3);
                    z12 = true;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    final boolean t0(String str, String str2) {
        if (str2 == null) {
            this.f16952a.a().q().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f16952a.a().q().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f16952a.a().q().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f16952a.a().q().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final void u(q5 q5Var, int i11) {
        Bundle bundle = q5Var.f16552d;
        int i12 = 0;
        boolean z11 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (r0(str) && (i12 = i12 + 1) > i11) {
                w6 w6Var = this.f16952a;
                if (!w6Var.w().H(null, c5.f15992f1) || !z11) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 37);
                    sb2.append("Event can't contain more than ");
                    sb2.append(i11);
                    sb2.append(" params");
                    w6Var.a().q().c(sb2.toString(), w6Var.D().a(q5Var.f16549a), w6Var.D().e(bundle));
                    m0(bundle, 5);
                }
                bundle.remove(str);
                z11 = true;
            }
        }
    }

    final boolean u0(String str, String str2) {
        if (str2 == null) {
            this.f16952a.a().q().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f16952a.a().q().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f16952a.a().q().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f16952a.a().q().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final void v(Parcelable[] parcelableArr, int i11) {
        kq.q.l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i12 = 0;
            boolean z11 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (r0(str) && !O(str, mr.t.f50016d) && (i12 = i12 + 1) > i11) {
                    w6 w6Var = this.f16952a;
                    if (!w6Var.w().H(null, c5.f15992f1) || !z11) {
                        n5 n5VarQ = w6Var.a().q();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 60);
                        sb2.append("Param can't contain more than ");
                        sb2.append(i11);
                        sb2.append(" item-scoped custom parameters");
                        n5VarQ.c(sb2.toString(), w6Var.D().b(str), w6Var.D().e(bundle));
                    }
                    m0(bundle, 28);
                    bundle.remove(str);
                    z11 = true;
                }
            }
        }
    }

    final boolean v0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f16952a.a().q().b("Name is required and can't be null. Type", str);
            return false;
        }
        kq.q.l(str2);
        String[] strArr3 = f16929i;
        for (int i11 = 0; i11 < 3; i11++) {
            if (str2.startsWith(strArr3[i11])) {
                this.f16952a.a().q().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && O(str2, strArr2)) {
            return true;
        }
        this.f16952a.a().q().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    final void w(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f16952a.C().A(bundle, str, bundle2.get(str));
            }
        }
    }

    final boolean w0(String str, int i11, String str2) {
        if (str2 == null) {
            this.f16952a.a().q().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i11) {
            return true;
        }
        this.f16952a.a().q().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i11), str2);
        return false;
    }

    final void x(Bundle bundle, int i11, String str, Object obj) {
        if (m0(bundle, i11)) {
            this.f16952a.w();
            bundle.putString("_ev", q(str, 40, true));
            if (obj != null) {
                kq.q.l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    final int x0(String str) {
        if (!u0("event", str)) {
            return 2;
        }
        if (!v0("event", mr.s.f50009a, mr.s.f50010b, str)) {
            return 13;
        }
        this.f16952a.w();
        return !w0("event", 40, str) ? 2 : 0;
    }

    final int y(String str, Object obj) {
        return "_ldl".equals(str) ? C0("user property referrer", str, o0(str), obj) : C0("user property", str, o0(str), obj) ? 0 : 7;
    }

    final int y0(String str) {
        if (!u0("user property", str)) {
            return 6;
        }
        if (!v0("user property", mr.u.f50017a, null, str)) {
            return 15;
        }
        this.f16952a.w();
        return !w0("user property", 24, str) ? 6 : 0;
    }

    final Object z(String str, Object obj) {
        return "_ldl".equals(str) ? n0(o0(str), obj, true, false, null) : n0(o0(str), obj, false, false, null);
    }

    final int z0(String str) {
        if (!t0("event param", str)) {
            return 3;
        }
        if (!v0("event param", null, null, str)) {
            return 14;
        }
        this.f16952a.w();
        return !w0("event param", 40, str) ? 3 : 0;
    }
}
