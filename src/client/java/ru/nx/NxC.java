package ru.nx;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
public class NxC implements ClientModInitializer{
 public static KeyBinding kd,kc,ks,kw,kh,ka,kp,kt,kv,kdm;
 @Override public void onInitializeClient(){
  kd=kb("dr",GLFW.GLFW_KEY_F6); kc=kb("co",GLFW.GLFW_KEY_F7); ks=kb("tr",GLFW.GLFW_KEY_F8);
  kw=kb("wv",GLFW.GLFW_KEY_F9); kh=kb("hu",GLFW.GLFW_KEY_F10); ka=kb("ar",GLFW.GLFW_KEY_F11);
  kp=kb("po",GLFW.GLFW_KEY_F12); kt=kb("to",GLFW.GLFW_KEY_H); kv=kb("vm",GLFW.GLFW_KEY_V); kdm=kb("di",GLFW.GLFW_KEY_G);
  Nx.r(); Nh.r(); Ah.r(); Ph.r(); Th.r(); Vm.r(); Dm.r();
  ClientTickEvents.END_CLIENT_TICK.register(m->{while(kd.wasPressed())Nx.dr=!Nx.dr;while(kc.wasPressed())Nx.co=!Nx.co;while(ks.wasPressed())Nx.tr=!Nx.tr;while(kw.wasPressed())Nx.wv=!Nx.wv;while(kh.wasPressed())Nh.v=!Nh.v;while(ka.wasPressed())Ah.v=!Ah.v;while(kp.wasPressed())Ph.v=!Ph.v;while(kt.wasPressed())Th.v=!Th.v;while(kv.wasPressed())Vm.v=!Vm.v;while(kdm.wasPressed())Dm.v=!Dm.v;});
 }
 private static KeyBinding kb(String s,int k){return KeyBindingHelper.registerKeyBinding(new KeyBinding("k.nx."+s,InputUtil.Type.KEYSYM,k,"c.nx"));}
}
