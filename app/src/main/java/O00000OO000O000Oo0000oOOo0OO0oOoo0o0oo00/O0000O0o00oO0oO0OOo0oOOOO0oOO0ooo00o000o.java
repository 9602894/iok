package O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o implements O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo {

    /* JADX INFO: renamed from: O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO, reason: collision with root package name */
    public static final O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO f388O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = new O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(50);

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public final O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 f389O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public final O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo, reason: collision with root package name */
    public final O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;

    /* JADX INFO: renamed from: O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, reason: collision with root package name */
    public final int f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;

    /* JADX INFO: renamed from: O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, reason: collision with root package name */
    public final int f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;

    /* JADX INFO: renamed from: O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, reason: collision with root package name */
    public final Class f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;

    /* JADX INFO: renamed from: O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, reason: collision with root package name */
    public final O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;

    /* JADX INFO: renamed from: O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, reason: collision with root package name */
    public final O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O00000OOoOOO00O00o0ooooooooO000ooooO0000 f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;

    public O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o(O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2, int i, int i2, O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O00000OOoOOO00O00o0ooooooooO000ooooO0000 o00000OOoOOO00O00o0ooooooooO000ooooO0000, Class cls, O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO o000000oooOoo00ooo0O0000000o00O0Oooo0OOO) {
        this.f389O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
        this.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
        this.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
        this.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = i;
        this.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = i2;
        this.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o00000OOoOOO00O00o0ooooooooO000ooooO0000;
        this.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = cls;
        this.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo
    public final void O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(MessageDigest messageDigest) {
        Object objO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = this.f389O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        synchronized (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000) {
            O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f417O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
            O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = (O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) ((ArrayDeque) o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f406O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO).poll();
            if (o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo == null) {
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo();
            }
            O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f413O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = 8;
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f414O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = byte[].class;
            objO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, byte[].class);
        }
        byte[] bArr = (byte[]) objO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        ByteBuffer.wrap(bArr).putInt(this.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0).putInt(this.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO).array();
        this.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(messageDigest);
        this.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(messageDigest);
        messageDigest.update(bArr);
        O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O00000OOoOOO00O00o0ooooooooO000ooooO0000 o00000OOoOOO00O00o0ooooooooO000ooooO0000 = this.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
        if (o00000OOoOOO00O00o0ooooooooO000ooooO0000 != null) {
            o00000OOoOOO00O00o0ooooooooO000ooooO0000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(messageDigest);
        }
        this.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(messageDigest);
        O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO o000000oooOoo00ooo0O0000000o00O0Oooo0OOO = f388O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
        Class cls = this.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
        byte[] bytes = (byte[]) o000000oooOoo00ooo0O0000000o00O0Oooo0OOO.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.f189O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
            o000000oooOoo00ooo0O0000000o00O0Oooo0OOO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f389O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(bArr);
    }

    @Override // O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo
    public final boolean equals(Object obj) {
        if (!(obj instanceof O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o)) {
            return false;
        }
        O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o = (O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o) obj;
        return this.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO == o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO && this.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 == o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 && O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(this.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) && this.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.equals(o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000) && this.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.equals(o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o) && this.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.equals(o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) && this.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.equals(o0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
    }

    @Override // O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo
    public final int hashCode() {
        int iHashCode = ((((this.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.hashCode() + (this.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.hashCode() * 31)) * 31) + this.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) * 31) + this.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O00000OOoOOO00O00o0ooooooooO000ooooO0000 o00000OOoOOO00O00o0ooooooooO000ooooO0000 = this.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
        if (o00000OOoOOO00O00o0ooooooooO000ooooO0000 != null) {
            iHashCode = (iHashCode * 31) + o00000OOoOOO00O00o0ooooooooO000ooooO0000.hashCode();
        }
        return this.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.f201O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.hashCode() + ((this.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f390O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o + ", signature=" + this.f391O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo + ", width=" + this.f392O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 + ", height=" + this.f393O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO + ", decodedResourceClass=" + this.f394O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 + ", transformation='" + this.f396O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 + "', options=" + this.f395O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo + '}';
    }
}
