package kq;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f45323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f45324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f45325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f45326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f45328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f45329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f45330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final pr.a f45331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f45332j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f45333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f2.b f45334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f45335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f45336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final pr.a f45337e = pr.a.f61878k;

        @NonNull
        public e a() {
            return new e(this.f45333a, this.f45334b, null, 0, null, this.f45335c, this.f45336d, this.f45337e, false);
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f45335c = str;
            return this;
        }

        @NonNull
        public final a c(Account account) {
            this.f45333a = account;
            return this;
        }

        @NonNull
        public final a d(@NonNull Collection collection) {
            if (this.f45334b == null) {
                this.f45334b = new f2.b();
            }
            this.f45334b.addAll(collection);
            return this;
        }

        @NonNull
        public final a e(@NonNull String str) {
            this.f45336d = str;
            return this;
        }
    }

    public e(Account account, @NonNull Set set, @NonNull Map map, int i11, View view, @NonNull String str, @NonNull String str2, pr.a aVar, boolean z11) {
        this.f45323a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f45324b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f45326d = map;
        this.f45328f = view;
        this.f45327e = i11;
        this.f45329g = str;
        this.f45330h = str2;
        this.f45331i = aVar == null ? pr.a.f61878k : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((d0) it.next()).f45321a);
        }
        this.f45325c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f45323a;
    }

    @NonNull
    public Account b() {
        Account account = this.f45323a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    @NonNull
    public Set<Scope> c() {
        return this.f45325c;
    }

    @NonNull
    public String d() {
        return this.f45329g;
    }

    @NonNull
    public Set<Scope> e() {
        return this.f45324b;
    }

    public final String f() {
        return this.f45330h;
    }

    @NonNull
    public final pr.a g() {
        return this.f45331i;
    }

    public final Integer h() {
        return this.f45332j;
    }

    public final void i(@NonNull Integer num) {
        this.f45332j = num;
    }
}
