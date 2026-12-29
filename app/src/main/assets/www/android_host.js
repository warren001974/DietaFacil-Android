/* Android transport for the original Windows application protocol. */
(()=>{'use strict';if(!window.DFAndroid)return;const listeners=new Set();const receive=data=>listeners.forEach(fn=>fn({data}));
window.chrome=window.chrome||{};window.chrome.webview={addEventListener:(type,fn)=>{if(type==='message')listeners.add(fn)},postMessage:m=>{
 if(m.df3Desktop==='load')setTimeout(()=>{try{receive({df3Desktop:'loaded',state:JSON.parse(window.DFAndroid.load())})}catch(e){receive({df3Desktop:'loadFailed'})}},0);
 if(m.df3Desktop==='save'){let success=false;try{success=window.DFAndroid.save(m.stateJson)}catch(e){}const result={df3Desktop:success||m.confirm?'saved':'error',success,confirm:m.confirm,message:m.message,requestId:m.requestId};setTimeout(()=>receive(result),0);}
}};
})();
