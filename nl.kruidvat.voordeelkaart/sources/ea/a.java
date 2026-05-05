package ea;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import jt.e;
import jt.l;
import jt.m;
import jt.n;
import qt.a;

/* JADX INFO: compiled from: EncryptedSharedPreferences.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class a implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f25310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> f25311b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f25312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f25313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final jt.a f25314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final e f25315f;

    /* JADX INFO: renamed from: ea.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncryptedSharedPreferences.java */
    private static final class SharedPreferencesEditorC0361a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f25316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SharedPreferences.Editor f25317b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f25319d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<String> f25318c = new CopyOnWriteArrayList();

        SharedPreferencesEditorC0361a(a aVar, SharedPreferences.Editor editor) {
            this.f25316a = aVar;
            this.f25317b = editor;
        }

        private void a() {
            if (this.f25319d.getAndSet(false)) {
                for (String str : this.f25316a.getAll().keySet()) {
                    if (!this.f25318c.contains(str) && !this.f25316a.g(str)) {
                        this.f25317b.remove(this.f25316a.d(str));
                    }
                }
            }
        }

        private void b() {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.f25316a.f25311b) {
                Iterator<String> it = this.f25318c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f25316a, it.next());
                }
            }
        }

        private void c(String str, byte[] bArr) {
            if (this.f25316a.g(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f25318c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair<String, String> pairE = this.f25316a.e(str, bArr);
                this.f25317b.putString((String) pairE.first, (String) pairE.second);
            } catch (GeneralSecurityException e11) {
                throw new SecurityException("Could not encrypt data: " + e11.getMessage(), e11);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            a();
            this.f25317b.apply();
            b();
            this.f25318c.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f25319d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            a();
            try {
                return this.f25317b.commit();
            } finally {
                b();
                this.f25318c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(b.BOOLEAN.c());
            byteBufferAllocate.put(z11 ? (byte) 1 : (byte) 0);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(b.FLOAT.c());
            byteBufferAllocate.putFloat(f11);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(b.INT.c());
            byteBufferAllocate.putInt(i11);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(b.LONG.c());
            byteBufferAllocate.putLong(j11);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(b.STRING.c());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            if (set == null) {
                set = new f2.b<>();
                set.add("__NULL__");
            }
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(b.STRING_SET.c());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            if (!this.f25316a.g(str)) {
                this.f25317b.remove(this.f25316a.d(str));
                this.f25318c.add(str);
                return this;
            }
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.java */
    private enum b {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int mId;

        b(int i11) {
            this.mId = i11;
        }

        public static b b(int i11) {
            if (i11 == 0) {
                return STRING;
            }
            if (i11 == 1) {
                return STRING_SET;
            }
            if (i11 == 2) {
                return INT;
            }
            if (i11 == 3) {
                return LONG;
            }
            if (i11 == 4) {
                return FLOAT;
            }
            if (i11 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int c() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.java */
    @Deprecated
    public enum c {
        AES256_SIV("AES256_SIV");

        private final String mDeterministicAeadKeyTemplateName;

        c(String str) {
            this.mDeterministicAeadKeyTemplateName = str;
        }

        l b() throws GeneralSecurityException {
            return m.a(this.mDeterministicAeadKeyTemplateName);
        }
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.java */
    @Deprecated
    public enum d {
        AES256_GCM("AES256_GCM");

        private final String mAeadKeyTemplateName;

        d(String str) {
            this.mAeadKeyTemplateName = str;
        }

        l b() throws GeneralSecurityException {
            return m.a(this.mAeadKeyTemplateName);
        }
    }

    a(String str, String str2, SharedPreferences sharedPreferences, jt.a aVar, e eVar) {
        this.f25312c = str;
        this.f25310a = sharedPreferences;
        this.f25313d = str2;
        this.f25314e = aVar;
        this.f25315f = eVar;
    }

    public static SharedPreferences a(Context context, String str, ea.b bVar, c cVar, d dVar) throws GeneralSecurityException, IOException {
        return b(str, bVar.b(), context, cVar, dVar);
    }

    @Deprecated
    public static SharedPreferences b(String str, String str2, Context context, c cVar, d dVar) throws GeneralSecurityException, IOException {
        pt.b.a();
        kt.a.b();
        Context applicationContext = context.getApplicationContext();
        n nVarD = new a.b().l(cVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).m("android-keystore://" + str2).f().d();
        n nVarD2 = new a.b().l(dVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).m("android-keystore://" + str2).f().d();
        return new a(str, str2, applicationContext.getSharedPreferences(str, 0), (jt.a) nVarD2.k(jt.a.class), (e) nVarD.k(e.class));
    }

    private Object f(String str) throws SecurityException {
        if (g(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strD = d(str);
            String string = this.f25310a.getString(strD, null);
            if (string == null) {
                return null;
            }
            byte[] bArrA = xt.e.a(string, 0);
            jt.a aVar = this.f25314e;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aVar.b(bArrA, strD.getBytes(charset)));
            byteBufferWrap.position(0);
            int i11 = byteBufferWrap.getInt();
            b bVarB = b.b(i11);
            if (bVarB == null) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i11);
            }
            int iOrdinal = bVarB.ordinal();
            if (iOrdinal == 0) {
                int i12 = byteBufferWrap.getInt();
                ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                byteBufferWrap.limit(i12);
                String string2 = charset.decode(byteBufferSlice).toString();
                if (string2.equals("__NULL__")) {
                    return null;
                }
                return string2;
            }
            if (iOrdinal == 1) {
                f2.b bVar = new f2.b();
                while (byteBufferWrap.hasRemaining()) {
                    int i13 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                    byteBufferSlice2.limit(i13);
                    byteBufferWrap.position(byteBufferWrap.position() + i13);
                    bVar.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                }
                if (bVar.size() == 1 && "__NULL__".equals(bVar.n(0))) {
                    return null;
                }
                return bVar;
            }
            if (iOrdinal == 2) {
                return Integer.valueOf(byteBufferWrap.getInt());
            }
            if (iOrdinal == 3) {
                return Long.valueOf(byteBufferWrap.getLong());
            }
            if (iOrdinal == 4) {
                return Float.valueOf(byteBufferWrap.getFloat());
            }
            if (iOrdinal == 5) {
                return Boolean.valueOf(byteBufferWrap.get() != 0);
            }
            throw new SecurityException("Unhandled type for encrypted pref value: " + bVarB);
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not decrypt value. " + e11.getMessage(), e11);
        }
    }

    String c(String str) {
        try {
            String str2 = new String(this.f25315f.b(xt.e.a(str, 0), this.f25312c.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not decrypt key. " + e11.getMessage(), e11);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!g(str)) {
            return this.f25310a.contains(d(str));
        }
        throw new SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    String d(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return xt.e.d(this.f25315f.a(str.getBytes(StandardCharsets.UTF_8), this.f25312c.getBytes()));
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt key. " + e11.getMessage(), e11);
        }
    }

    Pair<String, String> e(String str, byte[] bArr) throws GeneralSecurityException {
        String strD = d(str);
        return new Pair<>(strD, xt.e.d(this.f25314e.a(bArr, strD.getBytes(StandardCharsets.UTF_8))));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC0361a(this, this.f25310a.edit());
    }

    boolean g(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f25310a.getAll().entrySet()) {
            if (!g(entry.getKey())) {
                String strC = c(entry.getKey());
                map.put(strC, f(strC));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        Object objF = f(str);
        return objF instanceof Boolean ? ((Boolean) objF).booleanValue() : z11;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        Object objF = f(str);
        return objF instanceof Float ? ((Float) objF).floatValue() : f11;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        Object objF = f(str);
        return objF instanceof Integer ? ((Integer) objF).intValue() : i11;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        Object objF = f(str);
        return objF instanceof Long ? ((Long) objF).longValue() : j11;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objF = f(str);
        return objF instanceof String ? (String) objF : str2;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Object objF = f(str);
        Set<String> bVar = objF instanceof Set ? (Set) objF : new f2.b<>();
        return bVar.size() > 0 ? bVar : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f25311b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f25311b.remove(onSharedPreferenceChangeListener);
    }
}
