package io.grpc.internal;

import io.grpc.internal.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

/* JADX INFO: compiled from: JndiResourceResolverFactory.java */
/* JADX INFO: loaded from: classes5.dex */
final class z0 implements d0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Throwable f39647a = d();

    /* JADX INFO: compiled from: JndiResourceResolverFactory.java */
    static final class a implements c {
        a() {
        }

        private static void b() {
            if (z0.f39647a != null) {
                throw new UnsupportedOperationException("JNDI is not currently available", z0.f39647a);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void c(NamingEnumeration<?> namingEnumeration, NamingException namingException) throws NamingException {
            try {
                namingEnumeration.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void d(DirContext dirContext, NamingException namingException) throws NamingException {
            try {
                dirContext.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // io.grpc.internal.z0.c
        public List<String> a(String str, String str2) throws NamingException {
            b();
            String[] strArr = {str};
            ArrayList arrayList = new ArrayList();
            Hashtable hashtable = new Hashtable();
            hashtable.put("com.sun.jndi.ldap.connect.timeout", "5000");
            hashtable.put("com.sun.jndi.ldap.read.timeout", "5000");
            InitialDirContext initialDirContext = new InitialDirContext(hashtable);
            try {
                NamingEnumeration all = initialDirContext.getAttributes(str2, strArr).getAll();
                while (all.hasMore()) {
                    try {
                        NamingEnumeration all2 = ((Attribute) all.next()).getAll();
                        while (all2.hasMore()) {
                            try {
                                arrayList.add(String.valueOf(all2.next()));
                            } catch (NamingException e11) {
                                c(all2, e11);
                            }
                        }
                        all2.close();
                    } catch (NamingException e12) {
                        c(all, e12);
                    }
                }
                all.close();
            } catch (NamingException e13) {
                d(initialDirContext, e13);
            }
            initialDirContext.close();
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: JndiResourceResolverFactory.java */
    static final class b implements d0.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Logger f39648b = Logger.getLogger(b.class.getName());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f39649c = Pattern.compile("\\s+");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f39650a;

        public b(c cVar) {
            this.f39650a = cVar;
        }

        static String b(String str) {
            StringBuilder sb2 = new StringBuilder(str.length());
            int i11 = 0;
            boolean z11 = false;
            while (i11 < str.length()) {
                char cCharAt = str.charAt(i11);
                if (z11) {
                    if (cCharAt == '\"') {
                        z11 = false;
                    } else {
                        if (cCharAt == '\\') {
                            i11++;
                            cCharAt = str.charAt(i11);
                        }
                        sb2.append(cCharAt);
                    }
                } else if (cCharAt != ' ') {
                    if (cCharAt == '\"') {
                        z11 = true;
                    } else {
                        sb2.append(cCharAt);
                    }
                }
                i11++;
            }
            return sb2.toString();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // io.grpc.internal.d0.f
        public List<String> a(String str) throws NamingException {
            Logger logger = f39648b;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.log(level, "About to query TXT records for {0}", new Object[]{str});
            }
            List<String> listA = this.f39650a.a("TXT", "dns:///" + str);
            if (logger.isLoggable(level)) {
                logger.log(level, "Found {0} TXT records", new Object[]{Integer.valueOf(listA.size())});
            }
            ArrayList arrayList = new ArrayList(listA.size());
            Iterator<String> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(b(it.next()));
            }
            return Collections.unmodifiableList(arrayList);
        }
    }

    /* JADX INFO: compiled from: JndiResourceResolverFactory.java */
    interface c {
        List<String> a(String str, String str2) throws NamingException;
    }

    private static Throwable d() {
        try {
            Class.forName("javax.naming.directory.InitialDirContext");
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            return null;
        } catch (ClassNotFoundException e11) {
            return e11;
        } catch (Error e12) {
            return e12;
        } catch (RuntimeException e13) {
            return e13;
        }
    }

    @Override // io.grpc.internal.d0.g
    public d0.f a() {
        if (b() != null) {
            return null;
        }
        return new b(new a());
    }

    @Override // io.grpc.internal.d0.g
    public Throwable b() {
        return f39647a;
    }
}
