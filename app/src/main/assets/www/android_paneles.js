/* Retains every original navigation control and form. Only changes its layout. */
(()=>{'use strict';const side=document.querySelector('aside.sidebar');if(window.DF3_PAGE&&side){
 document.body.classList.add('df-android-page');const bar=document.createElement('div');bar.className='df-mobile-bar';const toggle=document.createElement('button');toggle.type='button';toggle.id='df-mobile-toggle';toggle.textContent='☰';toggle.setAttribute('aria-label','Abrir menú de navegación');toggle.setAttribute('aria-expanded','false');const brand=document.createElement('img');brand.src='../assets/marca_402.svg';brand.alt='Dieta Fácil';bar.append(toggle,brand);side.prepend(bar);
 const nav=side.querySelector('nav');
 const targets={'Inicio y perfil':'inicio','Objetivo diario':'objetivo','Configuración':'configuracion','Tipo de recetas':'recetas','Mi semana':'mi_semana','Lista de la compra':'compra','Mis menús guardados':'biblioteca','Guardar menú':'guardar','Imprimir menú':'imprimir',inicio:'inicio',objetivo:'objetivo',configuracion:'configuracion',recetas:'recetas',semana:'mi_semana',compra:'compra',guardados:'biblioteca',guardar:'guardar',imprimir:'imprimir'};
 // Añadimos solo un acceso al paso existente, sin crear una modalidad nueva.
 if(nav){const config=nav.querySelector('[data-dest="configuracion"],[data-nav="Configuración"]');if(config){const recipe=config.cloneNode(true);recipe.removeAttribute('aria-current');recipe.classList.remove('active');if(recipe.hasAttribute('data-dest'))recipe.setAttribute('data-dest','recetas');else recipe.setAttribute('data-nav','Tipo de recetas');recipe.querySelector('span').textContent='Tipo de recetas';recipe.querySelector('use')?.setAttribute('href','#ico-calendar');config.after(recipe);if(window.DF3_PAGE==='recetas'){config.classList.remove('active');config.removeAttribute('aria-current');recipe.classList.add('active');recipe.setAttribute('aria-current','page');}}}
 function refreshMenu(){let status={inicio:true,biblioteca:true};try{status=parent.DFAndroidMenuStatus?.()||status;}catch(_){}for(const btn of side.querySelectorAll('[data-dest],[data-nav]')){const key=targets[btn.getAttribute('data-dest')||btn.getAttribute('data-nav')];if(!key)continue;btn.disabled=!status[key];btn.setAttribute('aria-disabled',String(btn.disabled));btn.title=btn.disabled?'Completa primero los pasos necesarios':'';}}
 window.DFAndroidRefreshMenu=refreshMenu;
 function setOpen(open){toggle.setAttribute('aria-expanded',String(open));toggle.setAttribute('aria-label',open?'Cerrar menú de navegación':'Abrir menú de navegación');side.classList.toggle('df-mobile-open',open);}
 window.DFAndroidCloseMenu=()=>setOpen(false);
 toggle.onclick=()=>{const open=toggle.getAttribute('aria-expanded')!=='true';if(open)refreshMenu();setOpen(open);};
 side.addEventListener('click',e=>{const btn=e.target.closest('[data-nav],[data-dest]');if(btn&&!btn.disabled)setOpen(false);},true);
 window.addEventListener('message',e=>{if(e.source===parent&&e.data?.df3==='init')refreshMenu();});
 refreshMenu();
 // Atrás debe cerrar también las ventanas internas del panel (detalle real, alternativas y avisos).
 window.DFAndroidCloseOverlay=()=>{
  const real=document.querySelector('#df3-screen-dialog.open');if(real){const close=real.querySelector('[data-df3-close]');if(close)close.click();else real.click();return true;}
  const dialog=document.querySelector('dialog[open]');if(dialog){dialog.close();return true;}
  for(const [selector,button] of [['#wk-modal:not([hidden])','#wk-close'],['#k-modal:not([hidden])','#k-close'],['#modal:not([hidden])','#modal-close'],['#dialog-overlay.show','#dialog-close']]){if(document.querySelector(selector)){document.querySelector(button)?.click();return true;}}
  return false;
 };
 if(window.DF3_PAGE==='biblioteca'){const toolbar=document.querySelector('.library-toolbar');if(toolbar){const btn=document.createElement('button');btn.type='button';btn.className='gold-button';btn.textContent='Exportar copia JSON';btn.onclick=()=>parent.postMessage({df3:true,type:'export-menus'},'*');toolbar.append(btn);}}
 if(window.DF3_PAGE==='compra'&&parent.DFAndroid){window.print=()=>{const view=document.getElementById('print-view');if(view)parent.postMessage({df3:true,type:'android-print-shopping',html:'<!DOCTYPE html><html lang="es"><meta charset="utf-8"><style>body{font:14px Arial;color:#174b34;padding:20px}h1{font: bold 24px Georgia}h2{font-size:16px;border-bottom:1px solid #bd9952}li{margin:8px 0;break-inside:avoid}small{display:block;color:#444;margin:3px 0}p{line-height:1.5}</style><body>'+view.innerHTML+'</body></html>'},'*');};}
}else{document.body.classList.add('df-android-modal');}
})();
