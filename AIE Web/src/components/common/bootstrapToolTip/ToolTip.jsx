import OverlayTrigger from 'react-bootstrap/OverlayTrigger';
import Tooltip from 'react-bootstrap/Tooltip';

function BootStrapTooltip({item,text,postiion="right"}) {
  const renderTooltip = (props) => (
    <Tooltip id="button-tooltip" {...props}>
      {text}
    </Tooltip>
  );

  return (
    <OverlayTrigger
      placement={postiion}
      overlay={renderTooltip}
    >
      {item}
    </OverlayTrigger>
  );
}

export default BootStrapTooltip;