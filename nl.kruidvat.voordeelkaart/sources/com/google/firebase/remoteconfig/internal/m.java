package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.t;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f20117j = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[] f20118k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zv.e f20119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b<cu.a> f20120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f20121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f20122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Random f20123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f20124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConfigFetchHttpClient f20125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t f20126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, String> f20127i;

    /* JADX INFO: compiled from: ConfigFetchHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Date f20128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f20130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f20131d;

        private a(Date date, int i11, g gVar, String str) {
            this.f20128a = date;
            this.f20129b = i11;
            this.f20130c = gVar;
            this.f20131d = str;
        }

        public static a a(Date date, g gVar) {
            return new a(date, 1, gVar, null);
        }

        public static a b(g gVar, String str) {
            return new a(gVar.h(), 0, gVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public g d() {
            return this.f20130c;
        }

        String e() {
            return this.f20131d;
        }

        int f() {
            return this.f20129b;
        }
    }

    /* JADX INFO: compiled from: ConfigFetchHandler.java */
    public enum b {
        BASE("BASE"),
        REALTIME("REALTIME");

        private final String value;

        b(String str) {
            this.value = str;
        }

        String b() {
            return this.value;
        }
    }

    public m(zv.e eVar, yv.b<cu.a> bVar, Executor executor, com.google.android.gms.common.util.e eVar2, Random random, f fVar, ConfigFetchHttpClient configFetchHttpClient, t tVar, Map<String, String> map) {
        this.f20119a = eVar;
        this.f20120b = bVar;
        this.f20121c = executor;
        this.f20122d = eVar2;
        this.f20123e = random;
        this.f20124f = fVar;
        this.f20125g = configFetchHttpClient;
        this.f20126h = tVar;
        this.f20127i = map;
    }

    public static /* synthetic */ sr.j a(m mVar, sr.j jVar, sr.j jVar2, Date date, Map map, sr.j jVar3) {
        mVar.getClass();
        return !jVar.p() ? sr.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", jVar.k())) : !jVar2.p() ? sr.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", jVar2.k())) : mVar.l((String) jVar.l(), ((com.google.firebase.installations.f) jVar2.l()).b(), date, map);
    }

    public static /* synthetic */ sr.j c(m mVar, Date date, sr.j jVar) {
        mVar.x(jVar, date);
        return jVar;
    }

    private boolean f(long j11, Date date) {
        Date dateF = this.f20126h.f();
        if (dateF.equals(t.f20180f)) {
            return false;
        }
        return date.before(new Date(dateF.getTime() + TimeUnit.SECONDS.toMillis(j11)));
    }

    private FirebaseRemoteConfigServerException g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iA = firebaseRemoteConfigServerException.a();
        if (iA == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iA == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iA == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iA != 500) {
                switch (iA) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String h(long j11) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j11)));
    }

    private a k(String str, String str2, Date date, Map<String, String> map) throws FirebaseRemoteConfigException {
        Date date2;
        try {
            date2 = date;
            try {
                a aVarFetch = this.f20125g.fetch(this.f20125g.d(), str, str2, s(), this.f20126h.e(), map, p(), date2, this.f20126h.b());
                if (aVarFetch.d() != null) {
                    this.f20126h.n(aVarFetch.d().k());
                }
                if (aVarFetch.e() != null) {
                    this.f20126h.m(aVarFetch.e());
                }
                this.f20126h.j();
                return aVarFetch;
            } catch (FirebaseRemoteConfigServerException e11) {
                e = e11;
                FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
                t.a aVarV = v(firebaseRemoteConfigServerException.a(), date2);
                if (u(aVarV, firebaseRemoteConfigServerException.a())) {
                    throw new FirebaseRemoteConfigFetchThrottledException(aVarV.a().getTime());
                }
                throw g(firebaseRemoteConfigServerException);
            }
        } catch (FirebaseRemoteConfigServerException e12) {
            e = e12;
            date2 = date;
        }
    }

    private sr.j<a> l(String str, String str2, Date date, Map<String, String> map) {
        try {
            final a aVarK = k(str, str2, date, map);
            return aVarK.f() != 0 ? sr.m.f(aVarK) : this.f20124f.i(aVarK.d()).q(this.f20121c, new sr.i() { // from class: com.google.firebase.remoteconfig.internal.l
                @Override // sr.i
                public final sr.j a(Object obj) {
                    return sr.m.f(aVarK);
                }
            });
        } catch (FirebaseRemoteConfigException e11) {
            return sr.m.e(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sr.j<a> m(sr.j<g> jVar, long j11, final Map<String, String> map) {
        final m mVar;
        sr.j jVarJ;
        final Date date = new Date(this.f20122d.a());
        if (jVar.p() && f(j11, date)) {
            return sr.m.f(a.c(date));
        }
        Date dateO = o(date);
        if (dateO != null) {
            jVarJ = sr.m.e(new FirebaseRemoteConfigFetchThrottledException(h(dateO.getTime() - date.getTime()), dateO.getTime()));
            mVar = this;
        } else {
            final sr.j<String> id2 = this.f20119a.getId();
            final sr.j<com.google.firebase.installations.f> jVarA = this.f20119a.a(false);
            mVar = this;
            jVarJ = sr.m.k(id2, jVarA).j(this.f20121c, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.i
                @Override // sr.c
                public final Object a(sr.j jVar2) {
                    return m.a(this.f20107a, id2, jVarA, date, map, jVar2);
                }
            });
        }
        return jVarJ.j(mVar.f20121c, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.j
            @Override // sr.c
            public final Object a(sr.j jVar2) {
                return m.c(this.f20112a, date, jVar2);
            }
        });
    }

    private Date o(Date date) {
        Date dateA = this.f20126h.a().a();
        if (date.before(dateA)) {
            return dateA;
        }
        return null;
    }

    private Long p() {
        cu.a aVar = this.f20120b.get();
        if (aVar == null) {
            return null;
        }
        return (Long) aVar.d(true).get("_fot");
    }

    private long q(int i11) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f20118k;
        long millis = timeUnit.toMillis(iArr[Math.min(i11, iArr.length) - 1]);
        return (millis / 2) + ((long) this.f20123e.nextInt((int) millis));
    }

    private Map<String, String> s() {
        HashMap map = new HashMap();
        cu.a aVar = this.f20120b.get();
        if (aVar != null) {
            for (Map.Entry<String, Object> entry : aVar.d(false).entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    private boolean t(int i11) {
        return i11 == 429 || i11 == 502 || i11 == 503 || i11 == 504;
    }

    private boolean u(t.a aVar, int i11) {
        return aVar.b() > 1 || i11 == 429;
    }

    private t.a v(int i11, Date date) {
        if (t(i11)) {
            w(date);
        }
        return this.f20126h.a();
    }

    private void w(Date date) {
        int iB = this.f20126h.a().b() + 1;
        this.f20126h.l(iB, new Date(date.getTime() + q(iB)));
    }

    private void x(sr.j<a> jVar, Date date) {
        if (jVar.p()) {
            this.f20126h.r(date);
            return;
        }
        Exception excK = jVar.k();
        if (excK == null) {
            return;
        }
        if (excK instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f20126h.s();
        } else {
            this.f20126h.q();
        }
    }

    public sr.j<a> i() {
        return j(this.f20126h.h());
    }

    public sr.j<a> j(final long j11) {
        final HashMap map = new HashMap(this.f20127i);
        map.put("X-Firebase-RC-Fetch-Type", b.BASE.b() + "/1");
        return this.f20124f.e().j(this.f20121c, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.h
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return this.f20104a.m(jVar, j11, map);
            }
        });
    }

    public sr.j<a> n(b bVar, int i11) {
        final HashMap map = new HashMap(this.f20127i);
        map.put("X-Firebase-RC-Fetch-Type", bVar.b() + "/" + i11);
        return this.f20124f.e().j(this.f20121c, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.k
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return this.f20114a.m(jVar, 0L, map);
            }
        });
    }

    public long r() {
        return this.f20126h.g();
    }
}
