<!DOCTYPE html>
<html>
	<head></head>
	<body>
        <div class="row">
            <div class="col-xs-12">
                <strong><g:link controller="property" action="list">Real Estate</g:link></strong>
                <span class="pull-right bold">${rentalIncome}</span>
            </div>
            <div class="col-xs-12">
                <table class="table-spaced">
                    <tr>
                        <td>Properties:</td>
                        <td>${numOfProperties}</td>
                    </tr>
                    <tr>
                        <td>Renters:</td>
                        <td>${numOfRenters} / ${maxNumOfRenters}</td>
                    </tr>
                </table>
            </div>
        </div>
	</body>
</html>
