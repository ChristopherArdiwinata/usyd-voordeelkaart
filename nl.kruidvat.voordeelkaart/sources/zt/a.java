package zt;

import android.text.TextUtils;
import com.google.firebase.abt.AbtException;
import cu.a;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: AbtExperimentInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f93577g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final DateFormat f93578h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f93581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f93582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f93583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f93584f;

    public a(String str, String str2, String str3, Date date, long j11, long j12) {
        this.f93579a = str;
        this.f93580b = str2;
        this.f93581c = str3;
        this.f93582d = date;
        this.f93583e = j11;
        this.f93584f = j12;
    }

    static a a(a.c cVar) {
        String str = cVar.f22764d;
        if (str == null) {
            str = "";
        }
        return new a(cVar.f22762b, String.valueOf(cVar.f22763c), str, new Date(cVar.f22773m), cVar.f22765e, cVar.f22770j);
    }

    static a b(Map<String, String> map) throws AbtException {
        g(map);
        try {
            return new a(map.get("experimentId"), map.get("variantId"), map.containsKey("triggerEvent") ? map.get("triggerEvent") : "", f93578h.parse(map.get("experimentStartTime")), Long.parseLong(map.get("triggerTimeoutMillis")), Long.parseLong(map.get("timeToLiveMillis")));
        } catch (NumberFormatException e11) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e11);
        } catch (ParseException e12) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e12);
        }
    }

    private static void g(Map<String, String> map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : f93577g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    String c() {
        return this.f93579a;
    }

    long d() {
        return this.f93582d.getTime();
    }

    String e() {
        return this.f93580b;
    }

    a.c f(String str) {
        a.c cVar = new a.c();
        cVar.f22761a = str;
        cVar.f22773m = d();
        cVar.f22762b = this.f93579a;
        cVar.f22763c = this.f93580b;
        cVar.f22764d = TextUtils.isEmpty(this.f93581c) ? null : this.f93581c;
        cVar.f22765e = this.f93583e;
        cVar.f22770j = this.f93584f;
        return cVar;
    }
}
