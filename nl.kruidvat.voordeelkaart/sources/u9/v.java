package u9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0005\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"", "", "migrationStartAndEndVersions", "migrationsNotRequiredFrom", "Ll30/j0;", "b", "(Ljava/util/Set;Ljava/util/Set;)V", "Lu9/t;", "Lu9/c;", "configuration", "a", "(Lu9/t;Lu9/c;)V", "c", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/room/RoomDatabaseKt")
final /* synthetic */ class v {
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(u9.t r9, u9.c r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.s.i(r9, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.s.i(r10, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r1 = r9.x()
            int r2 = r1.size()
            boolean[] r3 = new boolean[r2]
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r4 = r1.hasNext()
            r5 = -1
            if (r4 == 0) goto L7b
            java.lang.Object r4 = r1.next()
            g40.d r4 = (g40.d) r4
            java.util.List<y9.a> r6 = r10.autoMigrationSpecs
            int r6 = r6.size()
            int r6 = r6 + r5
            if (r6 < 0) goto L4b
        L33:
            int r7 = r6 + (-1)
            java.util.List<y9.a> r8 = r10.autoMigrationSpecs
            java.lang.Object r8 = r8.get(r6)
            boolean r8 = r4.s(r8)
            if (r8 == 0) goto L46
            r5 = 1
            r3[r6] = r5
            r5 = r6
            goto L4b
        L46:
            if (r7 >= 0) goto L49
            goto L4b
        L49:
            r6 = r7
            goto L33
        L4b:
            if (r5 < 0) goto L57
            java.util.List<y9.a> r6 = r10.autoMigrationSpecs
            java.lang.Object r5 = r6.get(r5)
            r0.put(r4, r5)
            goto L1d
        L57:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "A required auto migration spec ("
            r9.append(r10)
            java.lang.String r10 = r4.t()
            r9.append(r10)
            java.lang.String r10 = ") is missing in the database configuration."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L7b:
            java.util.List<y9.a> r1 = r10.autoMigrationSpecs
            int r1 = r1.size()
            int r1 = r1 + r5
            if (r1 < 0) goto L99
        L84:
            int r4 = r1 + (-1)
            if (r1 >= r2) goto L91
            boolean r1 = r3[r1]
            if (r1 == 0) goto L91
            if (r4 >= 0) goto L8f
            goto L99
        L8f:
            r1 = r4
            goto L84
        L91:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            r9.<init>(r10)
            throw r9
        L99:
            java.util.List r9 = r9.j(r0)
            java.util.Iterator r9 = r9.iterator()
        La1:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r9.next()
            y9.b r0 = (y9.b) r0
            u9.t$e r1 = r10.migrationContainer
            int r2 = r0.startVersion
            int r3 = r0.endVersion
            boolean r1 = r1.c(r2, r3)
            if (r1 != 0) goto La1
            u9.t$e r1 = r10.migrationContainer
            r1.a(r0)
            goto La1
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.v.a(u9.t, u9.c):void");
    }

    public static final void b(Set<Integer> migrationStartAndEndVersions, Set<Integer> migrationsNotRequiredFrom) {
        kotlin.jvm.internal.s.i(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        kotlin.jvm.internal.s.i(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator<Integer> it = migrationStartAndEndVersions.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    public static final void c(t tVar, c configuration) {
        kotlin.jvm.internal.s.i(tVar, "<this>");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        Map<g40.d<?>, List<g40.d<?>>> mapA = tVar.A();
        boolean[] zArr = new boolean[mapA.size()];
        for (Map.Entry<g40.d<?>, List<g40.d<?>>> entry : mapA.entrySet()) {
            g40.d<?> key = entry.getKey();
            for (g40.d<?> dVar : entry.getValue()) {
                int size = configuration.typeConverters.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (dVar.s(configuration.typeConverters.get(size))) {
                            zArr[size] = true;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                    size = -1;
                } else {
                    size = -1;
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + dVar.t() + ") for " + key.t() + " is missing in the database configuration.").toString());
                }
                tVar.e(dVar, configuration.typeConverters.get(size));
            }
        }
        int size2 = configuration.typeConverters.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i12 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.typeConverters.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i12 < 0) {
                return;
            } else {
                size2 = i12;
            }
        }
    }
}
