package wv;

import android.content.Context;
import android.os.Build;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import l30.j0;
import mr.g0;

/* JADX INFO: compiled from: HeartBeatInfoStorage.java */
/* JADX INFO: loaded from: classes4.dex */
class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Preferences.Key<Long> f84710b = PreferencesKeys.longKey("fire-global");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Preferences.Key<Long> f84711c = PreferencesKeys.longKey("fire-count");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Preferences.Key<String> f84712d = PreferencesKeys.stringKey("last-used-date");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dv.c f84713a;

    public p(Context context, String str) {
        this.f84713a = new dv.c(context, "FirebaseHeartBeat" + str);
    }

    public static /* synthetic */ j0 a(long j11, MutablePreferences mutablePreferences) {
        mutablePreferences.set(f84710b, Long.valueOf(j11));
        return null;
    }

    public static /* synthetic */ j0 b(p pVar, String str, String str2, Preferences.Key key, MutablePreferences mutablePreferences) {
        pVar.getClass();
        Preferences.Key<String> key2 = f84712d;
        if (((String) dv.d.a(mutablePreferences, key2, "")).equals(str)) {
            Preferences.Key<Set<String>> keyI = pVar.i(mutablePreferences, str);
            if (keyI == null || keyI.getName().equals(str2)) {
                return null;
            }
            pVar.q(mutablePreferences, key, str);
            return null;
        }
        Preferences.Key<Long> key3 = f84711c;
        long jLongValue = ((Long) dv.d.a(mutablePreferences, key3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = pVar.e(mutablePreferences);
        }
        HashSet hashSet = new HashSet((Collection) dv.d.a(mutablePreferences, key, new HashSet()));
        hashSet.add(str);
        mutablePreferences.set(key, hashSet);
        mutablePreferences.set(key3, Long.valueOf(jLongValue + 1));
        mutablePreferences.set(key2, str);
        return null;
    }

    public static /* synthetic */ j0 c(p pVar, MutablePreferences mutablePreferences) {
        pVar.getClass();
        long j11 = 0;
        for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Preferences.Key<?> key = entry.getKey();
                Set set = (Set) entry.getValue();
                String strH = pVar.h(System.currentTimeMillis());
                if (set.contains(strH)) {
                    mutablePreferences.set(key, g0.a(new Object[]{strH}));
                    j11++;
                } else {
                    mutablePreferences.remove(key);
                }
            }
        }
        if (j11 == 0) {
            mutablePreferences.remove(f84711c);
            return null;
        }
        mutablePreferences.set(f84711c, Long.valueOf(j11));
        return null;
    }

    public static /* synthetic */ j0 d(p pVar, String str, MutablePreferences mutablePreferences) {
        pVar.getClass();
        mutablePreferences.set(f84712d, str);
        pVar.l(mutablePreferences, str);
        return null;
    }

    private synchronized long e(MutablePreferences mutablePreferences) {
        long j11;
        try {
            long jLongValue = ((Long) dv.d.a(mutablePreferences, f84711c, 0L)).longValue();
            String name = "";
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            name = entry.getKey().getName();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            mutablePreferences.set(PreferencesKeys.stringSetKey(name), hashSet2);
            j11 = jLongValue - 1;
            mutablePreferences.set(f84711c, Long.valueOf(j11));
        } catch (Throwable th2) {
            throw th2;
        }
        return j11;
    }

    private synchronized String h(long j11) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j11)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j11));
    }

    private synchronized Preferences.Key<Set<String>> i(MutablePreferences mutablePreferences, String str) {
        for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return PreferencesKeys.stringSetKey(entry.getKey().getName());
                    }
                }
            }
        }
        return null;
    }

    private synchronized void l(MutablePreferences mutablePreferences, String str) {
        try {
            Preferences.Key<Set<String>> keyI = i(mutablePreferences, str);
            if (keyI == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) dv.d.a(mutablePreferences, keyI, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                mutablePreferences.remove(keyI);
            } else {
                mutablePreferences.set(keyI, hashSet);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private synchronized void q(MutablePreferences mutablePreferences, Preferences.Key<Set<String>> key, String str) {
        l(mutablePreferences, str);
        HashSet hashSet = new HashSet((Collection) dv.d.a(mutablePreferences, key, new HashSet()));
        hashSet.add(str);
        mutablePreferences.set(key, hashSet);
    }

    synchronized void f() {
        this.f84713a.g(new z30.l() { // from class: wv.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.c(this.f84708a, (MutablePreferences) obj);
            }
        });
    }

    synchronized List<q> g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strH = h(System.currentTimeMillis());
            for (Map.Entry<Preferences.Key<?>, Object> entry : this.f84713a.h().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strH);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(q.a(entry.getKey().getName(), new ArrayList(hashSet)));
                    }
                }
            }
            p(System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    synchronized boolean j(long j11, long j12) {
        return h(j11).equals(h(j12));
    }

    synchronized void k() {
        final String strH = h(System.currentTimeMillis());
        this.f84713a.g(new z30.l() { // from class: wv.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.d(this.f84706a, strH, (MutablePreferences) obj);
            }
        });
    }

    synchronized boolean m(long j11) {
        return n(f84710b, j11);
    }

    synchronized boolean n(Preferences.Key<Long> key, long j11) {
        if (j(((Long) this.f84713a.j(key, -1L)).longValue(), j11)) {
            return false;
        }
        this.f84713a.k(key, Long.valueOf(j11));
        return true;
    }

    synchronized void o(long j11, final String str) {
        final String strH = h(j11);
        final Preferences.Key<Set<String>> keyStringSetKey = PreferencesKeys.stringSetKey(str);
        this.f84713a.g(new z30.l() { // from class: wv.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.b(this.f84702a, strH, str, keyStringSetKey, (MutablePreferences) obj);
            }
        });
    }

    synchronized void p(final long j11) {
        this.f84713a.g(new z30.l() { // from class: wv.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.a(j11, (MutablePreferences) obj);
            }
        });
    }
}
